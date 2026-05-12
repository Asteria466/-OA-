package com.example.campusoa.repository;

import com.example.campusoa.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApprovalRepository extends JpaRepository<Approval, Long> {
    List<Approval> findByUserId(Long userId);
    List<Approval> findAllByOrderByCreatedAtDesc();
}
