package com.example.boardpjt.model.repository;

import com.example.boardpjt.model.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // JPA Query Method
    // 게시물에 속한 댓글을 찾는 메서드
    List<Comment> findByPostIdOrderByCreatedAtAsc(Long postId);
    // findBy (~로 찾는다)
    // PostId
    // OrderBy (정렬) / CreatedAt (기준: 생성일자) / Asc (오름차순)
}
