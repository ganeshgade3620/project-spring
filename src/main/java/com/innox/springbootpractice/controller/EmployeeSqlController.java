package com.innox.springbootpractice.controller;

import com.innox.springbootpractice.model.EmployeeTable;
import com.innox.springbootpractice.service.EmployeeSqlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeSqlController {

    @Autowired
    private EmployeeSqlService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeTable> create(@RequestBody EmployeeTable employee) {
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @PostMapping("/addEmployees")
    public ResponseEntity<String> addEmployees(@RequestBody List<EmployeeTable> employees) {
        employeeService.saveAll(employees);
        return ResponseEntity.ok(employees.size() + " employees added successfully");
    }

    @GetMapping
    public ResponseEntity<List<EmployeeTable>> getAll() {
        return ResponseEntity.ok(employeeService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeTable> update(@PathVariable Long id, @RequestBody EmployeeTable employee) {
        return ResponseEntity.ok(employeeService.update(id, employee));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeTable> patch(@PathVariable Long id, @RequestBody EmployeeTable patchData) {
        Optional<EmployeeTable> optionalEmployee = employeeService.getById(id);
        if (optionalEmployee.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        EmployeeTable existing = optionalEmployee.get();
        if (patchData.getName() != null) existing.setName(patchData.getName());
        if (patchData.getDepartment() != null) existing.setDepartment(patchData.getDepartment());
        if (patchData.getSalary() != null) existing.setSalary(patchData.getSalary());

        EmployeeTable updated = employeeService.save(existing);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
