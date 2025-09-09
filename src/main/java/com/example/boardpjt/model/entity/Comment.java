package com.example.boardpjt.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Comment extends BaseEntity { // BaseEntity: 생성과 수정 일시
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    // 2개의 연절 지점 -> 작성자, 속한 글
    @ManyToOne(fetch = FetchType.LAZY) // EAGER: 즉시 로딩, LAZY: 지연 로딩
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount author; // 댓글의 작성자

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;
}
