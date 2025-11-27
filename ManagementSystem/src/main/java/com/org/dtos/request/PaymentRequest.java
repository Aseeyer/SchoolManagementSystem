package com.org.dtos.request;

import lombok.Data;

@Data
public class PaymentRequest {
    private String studentId;
    private double amount;
    private String date;
}
