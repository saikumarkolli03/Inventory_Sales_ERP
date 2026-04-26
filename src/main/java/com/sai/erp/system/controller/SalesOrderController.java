package com.sai.erp.system.controller;

import com.sai.erp.system.entity.SalesOrder;
import com.sai.erp.system.repository.SalesOrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales-orders")
@CrossOrigin
public class SalesOrderController {

    private final SalesOrderRepository repo;

    public SalesOrderController(SalesOrderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<SalesOrder> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public SalesOrder create(@RequestBody SalesOrder order) {
        return repo.save(order);
    }
}