package org.test.test.dto;

import org.test.test.entity.Ticket;

import java.time.LocalDateTime;
import java.util.List;

public record TicketResponse(
        Long id,
        String title,
        String description,
        String status,
        String priority,
        LocalDateTime createdAt,
        List<CommentResponse> comments
) {
    public static TicketResponse from(Ticket ticket) {
        List<CommentResponse> comments = ticket.getComments().stream()
                .map(CommentResponse::from)
                .toList();
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getStatus().getValue(),
                ticket.getPriority().getValue(),
                ticket.getCreatedAt(),
                comments
        );
    }
}
