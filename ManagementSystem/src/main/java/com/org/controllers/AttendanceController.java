package com.org.controllers;

import com.org.dtos.request.AttendanceRequest;
import com.org.dtos.response.AttendanceResponse;
import com.org.services.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<AttendanceResponse> markAttendance(@RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(attendanceService.markAttendance(request));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceForCourse(@PathVariable String courseId) {
        return ResponseEntity.ok(attendanceService.getAttendanceForCourse(courseId));
    }
}
