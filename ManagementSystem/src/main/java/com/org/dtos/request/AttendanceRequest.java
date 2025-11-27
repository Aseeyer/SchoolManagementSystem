package com.org.dtos.request;

import lombok.Data;

@Data
public class AttendanceRequest {
    private String studentId;
    private String courseId;
    private String date;
    private boolean present;
}
