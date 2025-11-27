package com.org.dtos.request;

import lombok.Data;

@Data
public class EnrollmentRequest {
    private String studentId;
    private String courseId;
}
