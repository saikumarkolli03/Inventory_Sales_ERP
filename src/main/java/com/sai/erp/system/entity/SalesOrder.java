package com.sai.erp.system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class SalesOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private double totalAmount;
    private String status;
}