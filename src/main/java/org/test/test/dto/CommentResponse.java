package org.test.test.dto;

import org.test.test.entity.Comment;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        Long ticketId,
        String message,
        LocalDateTime createdAt
) {
    public static CommentResponse from(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getTicket().getId(),
                comment.getMessage(),
                comment.getCreatedAt()
        );
    }
}
