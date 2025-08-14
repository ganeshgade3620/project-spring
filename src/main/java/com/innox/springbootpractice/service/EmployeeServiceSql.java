package com.innox.springbootpractice.service;

import com.innox.springbootpractice.model.EmployeeTable;
import com.innox.springbootpractice.repository.EmployeeSqlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceSql implements EmployeeSqlService {

    @Autowired
    private EmployeeSqlRepository employeeSqlRepository;

    @Override
    public EmployeeTable save(EmployeeTable employee) {
        return employeeSqlRepository.save(employee);
    }

    @Override
    public List<EmployeeTable> saveAll(List<EmployeeTable> employees) {
        return employeeSqlRepository.saveAll(employees);
    }

    @Override
    public List<EmployeeTable> getAll() {
        return employeeSqlRepository.findAll();
    }

    @Override
    public Optional<EmployeeTable> getById(Long id) {
        return employeeSqlRepository.findById(id);
    }

    @Override
    public EmployeeTable update(Long id, EmployeeTable updatedEmployee) {
        EmployeeTable existing = employeeSqlRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existing.setName(updatedEmployee.getName());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setSalary(updatedEmployee.getSalary());

        return employeeSqlRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        employeeSqlRepository.deleteById(id);
    }
}
