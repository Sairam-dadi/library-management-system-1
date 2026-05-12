package com.library.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "issue_records")
@Data
public class IssueRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    private LocalDate issueDate = LocalDate.now();

    private LocalDate dueDate = LocalDate.now().plusDays(14);

    private LocalDate returnDate;

    private double fineAmount = 0.0;

    // ISSUED | RETURNED | OVERDUE
    private String status = "ISSUED";
}
