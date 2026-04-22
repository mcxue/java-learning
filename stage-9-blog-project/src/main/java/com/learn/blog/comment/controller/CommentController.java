package com.learn.blog.comment.controller;

import com.learn.blog.comment.dto.CommentRequest;
import com.learn.blog.comment.dto.CommentResponse;
import com.learn.blog.comment.service.CommentService;
import com.learn.blog.common.ApiResponse;
import com.learn.blog.common.PageResult;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts/{postId}/comments")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @GetMapping
    public ApiResponse<PageResult<CommentResponse>> getCommentsByPost(
            @PathVariable Long postId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.success(commentService.getCommentsByPost(postId, page, size));
    }

    @PostMapping
    public ApiResponse<CommentResponse> createComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentRequest request) {
        return ApiResponse.success("评论成功", commentService.createComment(postId, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ApiResponse.success("删除成功", null);
    }

    @PostMapping("/{id}/like")
    public ApiResponse<Void> likeComment(@PathVariable Long id) {
        commentService.likeComment(id);
        return ApiResponse.success("点赞成功", null);
    }
}
