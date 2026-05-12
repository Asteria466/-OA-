package com.example.campusoa.controller;

import com.example.campusoa.entity.Notice;
import com.example.campusoa.repository.NoticeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notice")
@CrossOrigin(origins = "*")
public class NoticeController {

    private final NoticeRepository noticeRepository;

    public NoticeController(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getNoticeList() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Notice> notices = noticeRepository.findAllByOrderByCreatedAtDesc();
            result.put("code", 200);
            result.put("data", notices);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "获取公告列表失败");
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getNoticeById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Notice notice = noticeRepository.findById(id).orElse(null);
            if (notice != null) {
                result.put("code", 200);
                result.put("data", notice);
            } else {
                result.put("code", 400);
                result.put("msg", "公告不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "获取公告失败");
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addNotice(@RequestBody Notice notice) {
        Map<String, Object> result = new HashMap<>();
        try {
            Notice savedNotice = noticeRepository.save(notice);
            result.put("code", 200);
            result.put("msg", "添加成功");
            result.put("data", savedNotice);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "添加失败");
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateNotice(@PathVariable Long id, @RequestBody Notice notice) {
        Map<String, Object> result = new HashMap<>();
        try {
            Notice existingNotice = noticeRepository.findById(id).orElse(null);
            if (existingNotice != null) {
                existingNotice.setTitle(notice.getTitle());
                existingNotice.setContent(notice.getContent());
                existingNotice.setAuthor(notice.getAuthor());
                Notice updatedNotice = noticeRepository.save(existingNotice);
                result.put("code", 200);
                result.put("msg", "更新成功");
                result.put("data", updatedNotice);
            } else {
                result.put("code", 400);
                result.put("msg", "公告不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "更新失败");
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteNotice(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (noticeRepository.existsById(id)) {
                noticeRepository.deleteById(id);
                result.put("code", 200);
                result.put("msg", "删除成功");
            } else {
                result.put("code", 400);
                result.put("msg", "公告不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "删除失败");
        }
        return ResponseEntity.ok(result);
    }
}
