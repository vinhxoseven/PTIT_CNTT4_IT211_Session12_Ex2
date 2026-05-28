package re.exam.controller;

import re.exam.model.Course;
import re.exam.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        log.info("Request: GET /api/courses - getAll");
        try {
            return ResponseEntity.ok(courseService.findAll());
        } catch (RuntimeException e) {
            log.error("Lỗi khi lấy danh sách khóa học: {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        log.info("Request: GET /api/courses/{} - getById", id);
        try {
            return courseService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            log.error("Lỗi khi lấy khóa học ID={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        log.info("Request: POST /api/courses - create");
        try {
            Course created = courseService.create(course);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            log.error("Lỗi khi tạo khóa học: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course course) {
        log.info("Request: PUT /api/courses/{} - update", id);
        try {
            return courseService.update(id, course)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            log.error("Lỗi khi cập nhật khóa học ID={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("Request: DELETE /api/courses/{} - delete", id);
        try {
            if (courseService.delete(id)) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            log.error("Lỗi khi xóa khóa học ID={}: {}", id, e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
