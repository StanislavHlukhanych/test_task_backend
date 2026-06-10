package org.test.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.test.test.entity.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTicketIdOrderByCreatedAtAsc(Long ticketId);
}
