package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.CourseSchedule;
import com.scholarsoft.backend.repository.CourseScheduleRepository;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
public class SchedulingService {

    private final CourseScheduleRepository scheduleRepository;

    public SchedulingService(CourseScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    /**
     * Checks if a professor has any overlapping schedules on a given day/time.
     */
    public boolean hasProfessorConflict(UUID professorId, DayOfWeek day, LocalTime start, LocalTime end) {
        List<CourseSchedule> schedules = scheduleRepository.findByProfessorIdAndDayOfWeek(professorId, day);
        return schedules.stream().anyMatch(s -> isOverlapping(start, end, s.getStartTime(), s.getEndTime()));
    }

    /**
     * Checks if a room has any overlapping schedules on a given day/time.
     */
    public boolean hasRoomConflict(String room, DayOfWeek day, LocalTime start, LocalTime end) {
        List<CourseSchedule> schedules = scheduleRepository.findByRoomAndDayOfWeek(room, day);
        return schedules.stream().anyMatch(s -> isOverlapping(start, end, s.getStartTime(), s.getEndTime()));
    }

    private boolean isOverlapping(LocalTime start1, LocalTime end1, LocalTime start2, LocalTime end2) {
        // (StartA < EndB) and (EndA > StartB)
        return start1.isBefore(end2) && end1.isAfter(start2);
    }

    public List<CourseSchedule> getProfessorTimetable(UUID professorId) {
        return scheduleRepository.findByProfessorId(professorId);
    }

    public List<CourseSchedule> getCourseTimetable(UUID courseId) {
        return scheduleRepository.findByCourseId(courseId);
    }
}
