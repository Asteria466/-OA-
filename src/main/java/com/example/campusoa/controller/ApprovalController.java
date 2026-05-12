package com.example.campusoa.controller;

import com.example.campusoa.entity.Approval;
import com.example.campusoa.repository.ApprovalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/approval")
@CrossOrigin(origins = "*")
public class ApprovalController {

    private final ApprovalRepository approvalRepository;

    public ApprovalController(ApprovalRepository approvalRepository) {
        this.approvalRepository = approvalRepository;
    }

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getApprovalList() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Approval> approvals = approvalRepository.findAllByOrderByCreatedAtDesc();
            result.put("code", 200);
            result.put("data", approvals);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "获取审批列表失败");
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getApprovalByUser(@PathVariable Long userId) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Approval> approvals = approvalRepository.findByUserId(userId);
            result.put("code", 200);
            result.put("data", approvals);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "获取审批列表失败");
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getApprovalById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Approval approval = approvalRepository.findById(id).orElse(null);
            if (approval != null) {
                result.put("code", 200);
                result.put("data", approval);
            } else {
                result.put("code", 400);
                result.put("msg", "审批记录不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "获取审批记录失败");
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addApproval(@RequestBody Approval approval) {
        Map<String, Object> result = new HashMap<>();
        try {
            Approval savedApproval = approvalRepository.save(approval);
            result.put("code", 200);
            result.put("msg", "提交成功");
            result.put("data", savedApproval);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "提交失败");
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateApprovalStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        Map<String, Object> result = new HashMap<>();
        try {
            Approval approval = approvalRepository.findById(id).orElse(null);
            if (approval != null) {
                approval.setStatus(request.get("status"));
                Approval updatedApproval = approvalRepository.save(approval);
                result.put("code", 200);
                result.put("msg", "审批成功");
                result.put("data", updatedApproval);
            } else {
                result.put("code", 400);
                result.put("msg", "审批记录不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "审批失败");
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteApproval(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (approvalRepository.existsById(id)) {
                approvalRepository.deleteById(id);
                result.put("code", 200);
                result.put("msg", "删除成功");
            } else {
                result.put("code", 400);
                result.put("msg", "审批记录不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "删除失败");
        }
        return ResponseEntity.ok(result);
    }
}
