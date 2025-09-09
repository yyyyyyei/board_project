package com.example.boardpjt.model.dto;

public class CommentDTO {
    public record Request(
            Long postId,
            String content,
            String username
    ) {}

    public record Response(
            Long id,
            Long postId,
            String content,
            String username,
            String createdAt
    ) {}
}
