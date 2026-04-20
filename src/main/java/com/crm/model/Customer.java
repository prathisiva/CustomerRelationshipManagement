package com.crm.model;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;


@Data
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String customerName;

    @NotBlank(message = "DOB is required")
    private String customerDob;

    @NotBlank(message = "Phone is required")
    private String customerPhone;

    @Email(message = "Invalid email")
    private String customerEmail;

    private String customerAddress;
    @ManyToOne
    @JoinColumn(name = "education_id")
    private Education customerEducation;

    @ManyToOne
    @JoinColumn(name = "designation_id")
    private Designation customerDesignation;
    private String imageName;
}