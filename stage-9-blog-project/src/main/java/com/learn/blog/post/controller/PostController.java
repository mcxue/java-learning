package com.learn.blog.post.controller;

import com.learn.blog.common.ApiResponse;
import com.learn.blog.common.PageResult;
import com.learn.blog.post.dto.PostRequest;
import com.learn.blog.post.dto.PostResponse;
import com.learn.blog.post.service.PostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @GetMapping
    public ApiResponse<PageResult<PostResponse>> getPublishedPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(postService.getPublishedPosts(page, size));
    }

    @GetMapping("/category/{categoryId}")
    public ApiResponse<PageResult<PostResponse>> getPostsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(postService.getPostsByCategory(categoryId, page, size));
    }

    @GetMapping("/author/{authorId}")
    public ApiResponse<PageResult<PostResponse>> getPostsByAuthor(
            @PathVariable Long authorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(postService.getPostsByAuthor(authorId, page, size));
    }

    @GetMapping("/{id}")
    public ApiResponse<PostResponse> getPostById(@PathVariable Long id) {
        return ApiResponse.success(postService.getPostById(id));
    }

    @PostMapping
    public ApiResponse<PostResponse> createPost(@Valid @RequestBody PostRequest request) {
        return ApiResponse.success("创建成功", postService.createPost(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<PostResponse> updatePost(@PathVariable Long id, @Valid @RequestBody PostRequest request) {
        return ApiResponse.success("更新成功", postService.updatePost(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ApiResponse.success("删除成功", null);
    }

    @PostMapping("/{id}/like")
    public ApiResponse<Void> likePost(@PathVariable Long id) {
        postService.likePost(id);
        return ApiResponse.success("点赞成功", null);
    }
}
