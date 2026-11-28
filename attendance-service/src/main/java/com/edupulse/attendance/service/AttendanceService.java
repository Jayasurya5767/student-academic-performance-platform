
package com.edupulse.attendance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edupulse.attendance.entity.Attendance;
import com.edupulse.attendance.repository.AttendanceRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository repository;

    public AttendanceService(AttendanceRepository repository) {
        this.repository = repository;
    }

    // Add attendance
    public Attendance addAttendance(Attendance attendance) {
        return repository.save(attendance);
    }

    // Get all attendance records
    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    // Get attendance by ID
    public Attendance getAttendanceById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Attendance not found"));
    }

    // Update attendance
    public Attendance updateAttendance(Long id, Attendance attendance) {

        Attendance old = getAttendanceById(id);

        old.setStudentId(attendance.getStudentId());
        old.setAttendanceDate(attendance.getAttendanceDate());
        old.setStatus(attendance.getStatus());

        return repository.save(old);
    }

    // Delete attendance
    public void deleteAttendance(Long id) {
        repository.deleteById(id);
    }
}
