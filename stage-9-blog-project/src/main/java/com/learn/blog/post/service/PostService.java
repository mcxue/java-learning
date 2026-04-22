package com.learn.blog.post.service;

import com.learn.blog.category.entity.Category;
import com.learn.blog.category.repository.CategoryRepository;
import com.learn.blog.common.PageResult;
import com.learn.blog.exception.BusinessException;
import com.learn.blog.post.dto.PostRequest;
import com.learn.blog.post.dto.PostResponse;
import com.learn.blog.post.entity.Post;
import com.learn.blog.post.repository.PostRepository;
import com.learn.blog.security.JwtTokenProvider;
import com.learn.blog.user.entity.User;
import com.learn.blog.user.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private HttpServletRequest httpServletRequest;

    public PageResult<PostResponse> getPublishedPosts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Post> postPage = postRepository.findByPublishedTrueOrderByCreatedAtDesc(pageable);
        return toPageResult(postPage);
    }

    public PageResult<PostResponse> getPostsByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Post> postPage = postRepository.findByCategoryIdAndPublishedTrueOrderByCreatedAtDesc(categoryId, pageable);
        return toPageResult(postPage);
    }

    public PageResult<PostResponse> getPostsByAuthor(Long authorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Post> postPage = postRepository.findByAuthorIdOrderByCreatedAtDesc(authorId, pageable);
        return toPageResult(postPage);
    }

    @Transactional
    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "文章不存在"));

        if (post.getPublished()) {
            postRepository.incrementViewCount(id);
        }

        return toResponse(post);
    }

    public PostResponse createPost(PostRequest request) {
        User author = getCurrentUser();
        if (author == null) {
            throw new BusinessException(401, "请先登录");
        }

        Category category = null;
        if (request.getCategoryId() != null) {
            category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new BusinessException(404, "分类不存在"));
        }

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setSummary(request.getSummary() != null ? request.getSummary() : generateSummary(request.getContent()));
        post.setAuthor(author);
        post.setCategory(category);
        post.setPublished(request.getPublished() != null ? request.getPublished() : true);

        post = postRepository.save(post);
        return toResponse(post);
    }

    public PostResponse updatePost(Long id, PostRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "文章不存在"));

        User currentUser = getCurrentUser();
        if (currentUser == null || !post.getAuthor().getId().equals(currentUser.getId())) {
            throw new BusinessException(403, "无权修改此文章");
        }

        Category category = null;
        if (request.getCategoryId() != null) {
            category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new BusinessException(404, "分类不存在"));
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setSummary(request.getSummary() != null ? request.getSummary() : generateSummary(request.getContent()));
        post.setCategory(category);
        if (request.getPublished() != null) {
            post.setPublished(request.getPublished());
        }

        post = postRepository.save(post);
        return toResponse(post);
    }

    public void deletePost(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "文章不存在"));

        User currentUser = getCurrentUser();
        if (currentUser == null || !post.getAuthor().getId().equals(currentUser.getId())) {
            throw new BusinessException(403, "无权删除此文章");
        }

        postRepository.deleteById(id);
    }

    @Transactional
    public void likePost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new BusinessException(404, "文章不存在");
        }
        postRepository.incrementLikeCount(id);
    }

    private User getCurrentUser() {
        String token = httpServletRequest.getHeader("Authorization");
        if (StringUtils.hasText(token) && token.startsWith("Bearer ")) {
            token = token.substring(7);
            if (jwtTokenProvider.validateToken(token)) {
                String username = jwtTokenProvider.getUsernameFromToken(token);
                return userRepository.findByUsername(username).orElse(null);
            }
        }
        return null;
    }

    private String generateSummary(String content) {
        if (content == null) return "";
        String text = content.replaceAll("<[^>]+>", "").replaceAll("\\s+", " ").trim();
        return text.length() > 200 ? text.substring(0, 200) + "..." : text;
    }

    private PostResponse toResponse(Post post) {
        PostResponse.AuthorInfo authorInfo = new PostResponse.AuthorInfo(
                post.getAuthor().getId(),
                post.getAuthor().getUsername(),
                post.getAuthor().getNickname()
        );

        PostResponse.CategoryInfo categoryInfo = null;
        if (post.getCategory() != null) {
            categoryInfo = new PostResponse.CategoryInfo(
                    post.getCategory().getId(),
                    post.getCategory().getName()
            );
        }

        return new PostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getSummary(),
                authorInfo,
                categoryInfo,
                post.getViewCount(),
                post.getLikeCount(),
                post.getPublished(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }

    private PageResult<PostResponse> toPageResult(Page<Post> postPage) {
        List<PostResponse> content = postPage.getContent()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return new PageResult<>(
                content,
                postPage.getNumber(),
                postPage.getSize(),
                postPage.getTotalElements(),
                postPage.getTotalPages()
        );
    }
}
