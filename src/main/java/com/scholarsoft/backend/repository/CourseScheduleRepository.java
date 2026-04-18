package com.scholarsoft.backend.repository;

import com.scholarsoft.backend.model.CourseSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.DayOfWeek;
import java.util.List;
import java.util.UUID;

@Repository
public interface CourseScheduleRepository extends JpaRepository<CourseSchedule, UUID> {
    List<CourseSchedule> findByCourseId(UUID courseId);
    List<CourseSchedule> findByProfessorId(UUID professorId);
    List<CourseSchedule> findByProfessorIdAndDayOfWeek(UUID professorId, DayOfWeek dayOfWeek);
    List<CourseSchedule> findByRoomAndDayOfWeek(String room, DayOfWeek dayOfWeek);
}
