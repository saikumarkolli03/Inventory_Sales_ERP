package com.sai.erp.system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customer;
    private double total;
    private String status;
}