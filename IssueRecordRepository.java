package com.library.repository;

import com.library.model.IssueRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {
    List<IssueRecord> findByStatus(String status);
    List<IssueRecord> findByMember_MemberId(Long memberId);
    List<IssueRecord> findByBook_BookId(Long bookId);
    List<IssueRecord> findByDueDateBeforeAndStatus(LocalDate date, String status);
}
