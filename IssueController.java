package com.library.controller;

import com.library.model.IssueRecord;
import com.library.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/issue")
@CrossOrigin(origins = "*")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @PostMapping("/issue")
    public ResponseEntity<IssueRecord> issueBook(@RequestBody Map<String, Long> body) {
        Long bookId = body.get("bookId");
        Long memberId = body.get("memberId");
        return ResponseEntity.ok(issueService.issueBook(bookId, memberId));
    }

    @PostMapping("/return/{recordId}")
    public ResponseEntity<IssueRecord> returnBook(@PathVariable Long recordId) {
        return ResponseEntity.ok(issueService.returnBook(recordId));
    }

    @GetMapping("/issued")
    public List<IssueRecord> getAllIssued() {
        return issueService.getAllIssued();
    }

    @GetMapping("/overdue")
    public List<IssueRecord> getOverdue() {
        return issueService.getOverdueRecords();
    }

    @GetMapping("/member/{memberId}")
    public List<IssueRecord> getByMember(@PathVariable Long memberId) {
        return issueService.getHistoryByMember(memberId);
    }

    @GetMapping("/book/{bookId}")
    public List<IssueRecord> getByBook(@PathVariable Long bookId) {
        return issueService.getHistoryByBook(bookId);
    }
}
