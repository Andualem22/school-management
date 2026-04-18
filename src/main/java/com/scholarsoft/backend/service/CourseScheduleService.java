package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.CourseSchedule;
import com.scholarsoft.backend.repository.CourseScheduleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CourseScheduleService {

    private final CourseScheduleRepository courseScheduleRepository;

    public CourseScheduleService(CourseScheduleRepository courseScheduleRepository) {
        this.courseScheduleRepository = courseScheduleRepository;
    }

    public List<CourseSchedule> getAll() {
        return courseScheduleRepository.findAll();
    }

    public Optional<CourseSchedule> getById(UUID id) {
        return courseScheduleRepository.findById(id);
    }

    public CourseSchedule create(CourseSchedule entity) {
        return courseScheduleRepository.save(entity);
    }

    public CourseSchedule update(UUID id, CourseSchedule entity) {
        if (!courseScheduleRepository.existsById(id)) {
            throw new RuntimeException("CourseSchedule not found for id: " + id);
        }
        entity.setId(id);
        return courseScheduleRepository.save(entity);
    }

    public void delete(UUID id) {
        courseScheduleRepository.deleteById(id);
    }

    public java.util.List<CourseSchedule> findByCourseId(UUID courseId) {
        return courseScheduleRepository.findByCourseId(courseId);
    }
}
