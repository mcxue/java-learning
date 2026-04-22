package com.learn.blog.comment.service;

import com.learn.blog.comment.dto.CommentRequest;
import com.learn.blog.comment.dto.CommentResponse;
import com.learn.blog.comment.entity.Comment;
import com.learn.blog.comment.repository.CommentRepository;
import com.learn.blog.common.PageResult;
import com.learn.blog.exception.BusinessException;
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

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {
    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private HttpServletRequest httpServletRequest;

    public PageResult<CommentResponse> getCommentsByPost(Long postId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Comment> commentPage = commentRepository.findByPostIdAndParentIsNullOrderByCreatedAtDesc(postId, pageable);

        List<CommentResponse> content = commentPage.getContent()
                .stream()
                .map(this::toResponseWithReplies)
                .collect(Collectors.toList());

        return new PageResult<>(
                content,
                commentPage.getNumber(),
                commentPage.getSize(),
                commentPage.getTotalElements(),
                commentPage.getTotalPages()
        );
    }

    public CommentResponse createComment(Long postId, CommentRequest request) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(404, "文章不存在"));

        User author = getCurrentUser();
        if (author == null) {
            throw new BusinessException(401, "请先登录");
        }

        Comment parent = null;
        if (request.getParentId() != null) {
            parent = commentRepository.findById(request.getParentId())
                    .orElseThrow(() -> new BusinessException(404, "父评论不存在"));
        }

        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setPost(post);
        comment.setAuthor(author);
        comment.setParent(parent);

        comment = commentRepository.save(comment);
        return toResponse(comment);
    }

    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "评论不存在"));

        User currentUser = getCurrentUser();
        if (currentUser == null || !comment.getAuthor().getId().equals(currentUser.getId())) {
            throw new BusinessException(403, "无权删除此评论");
        }

        commentRepository.deleteById(id);
    }

    @Transactional
    public void likeComment(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new BusinessException(404, "评论不存在");
        }
        commentRepository.incrementLikeCount(id);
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

    private CommentResponse toResponse(Comment comment) {
        CommentResponse.AuthorInfo authorInfo = new CommentResponse.AuthorInfo(
                comment.getAuthor().getId(),
                comment.getAuthor().getUsername(),
                comment.getAuthor().getNickname()
        );

        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                authorInfo,
                comment.getParent() != null ? comment.getParent().getId() : null,
                comment.getLikeCount(),
                null,
                comment.getCreatedAt()
        );
    }

    private CommentResponse toResponseWithReplies(Comment comment) {
        CommentResponse response = toResponse(comment);

        Pageable pageable = PageRequest.of(0, 100);
        List<CommentResponse> replies = commentRepository.findByParentIdOrderByCreatedAtAsc(comment.getId(), pageable)
                .getContent()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        response.setReplies(replies);
        return response;
    }
}
