package com.crm.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Designation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Developer, Manager etc
}