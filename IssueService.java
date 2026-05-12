package com.library.service;

import com.library.model.Book;
import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.repository.BookRepository;
import com.library.repository.IssueRecordRepository;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class IssueService {

    @Autowired private IssueRecordRepository issueRepo;
    @Autowired private BookRepository bookRepo;
    @Autowired private MemberRepository memberRepo;

    private static final double FINE_PER_DAY = 5.0; // ₹5 per overdue day

    public IssueRecord issueBook(Long bookId, Long memberId) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found: " + bookId));
        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found: " + memberId));

        if (!member.isActive())
            throw new RuntimeException("Member account is inactive.");
        if (book.getAvailableCopies() < 1)
            throw new RuntimeException("No copies available for: " + book.getTitle());

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);

        IssueRecord record = new IssueRecord();
        record.setBook(book);
        record.setMember(member);
        record.setIssueDate(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(14));
        record.setStatus("ISSUED");
        return issueRepo.save(record);
    }

    public IssueRecord returnBook(Long recordId) {
        IssueRecord record = issueRepo.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Record not found: " + recordId));

        if ("RETURNED".equals(record.getStatus()))
            throw new RuntimeException("Book already returned.");

        LocalDate today = LocalDate.now();
        record.setReturnDate(today);

        long overdueDays = ChronoUnit.DAYS.between(record.getDueDate(), today);
        if (overdueDays > 0)
            record.setFineAmount(overdueDays * FINE_PER_DAY);

        record.setStatus("RETURNED");

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepo.save(book);

        return issueRepo.save(record);
    }

    public List<IssueRecord> getAllIssued() {
        return issueRepo.findByStatus("ISSUED");
    }

    public List<IssueRecord> getOverdueRecords() {
        // Mark overdue in DB before returning
        List<IssueRecord> overdue = issueRepo.findByDueDateBeforeAndStatus(LocalDate.now(), "ISSUED");
        overdue.forEach(r -> r.setStatus("OVERDUE"));
        issueRepo.saveAll(overdue);
        return overdue;
    }

    public List<IssueRecord> getHistoryByMember(Long memberId) {
        return issueRepo.findByMember_MemberId(memberId);
    }

    public List<IssueRecord> getHistoryByBook(Long bookId) {
        return issueRepo.findByBook_BookId(bookId);
    }
}
