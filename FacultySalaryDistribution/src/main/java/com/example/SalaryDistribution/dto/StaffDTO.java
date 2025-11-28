package com.example.SalaryDistribution.dto;

import lombok.Data;

@Data
public class StaffDTO {
    private Long staffId;
    private String firstName;
    private String lastName;
    private String email;
    private String title;
    private String photographPath;
    private DepartmentDTO department;
    private String googleId;
    private String profilePictureUrl;
}
