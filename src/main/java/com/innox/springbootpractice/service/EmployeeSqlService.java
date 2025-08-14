package com.innox.springbootpractice.service;

import com.innox.springbootpractice.model.EmployeeTable;

import java.util.List;
import java.util.Optional;

public interface EmployeeSqlService {
    EmployeeTable save(EmployeeTable employee);
    List<EmployeeTable> saveAll(List<EmployeeTable> employees);
    List<EmployeeTable> getAll();
    Optional<EmployeeTable> getById(Long id);
    EmployeeTable update(Long id, EmployeeTable employee);
    void delete(Long id);
}
