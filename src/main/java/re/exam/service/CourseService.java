package re.exam.service;

import re.exam.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
public class CourseService {

    private final List<Course> courses = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(Long id) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId().equals(id)).findFirst();
        if (course.isEmpty()) {
            log.warn("Không tìm thấy Course với ID: {}", id);
        }
        return course;
    }

    public Course create(Course course) {
        course.setId(idCounter.getAndIncrement());
        courses.add(course);
        log.info("Tạo mới khóa học thành công: {}", course.getCourseName());
        return course;
    }

    public Optional<Course> update(Long id, Course updated) {
        Optional<Course> existing = findById(id);
        if (existing.isPresent()) {
            Course course = existing.get();
            course.setCourseName(updated.getCourseName());
            course.setInstructor(updated.getInstructor());
            course.setDurationHours(updated.getDurationHours());
            course.setFee(updated.getFee());
            log.info("Cập nhật khóa học thành công: ID={}", id);
            return Optional.of(course);
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        Optional<Course> course = findById(id);
        if (course.isPresent()) {
            courses.remove(course.get());
            return true;
        }
        return false;
    }
}
