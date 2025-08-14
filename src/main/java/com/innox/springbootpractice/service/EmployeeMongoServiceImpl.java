package com.innox.springbootpractice.service;

import com.innox.springbootpractice.model.mongo.EmployeeDocument;
import com.innox.springbootpractice.repository.EmployeeMongoRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeMongoServiceImpl implements EmployeeMongoService {

    private final EmployeeMongoRepository employeeMongoRepository;

    @Autowired
    public EmployeeMongoServiceImpl(EmployeeMongoRepository employeeMongoRepository) {
        this.employeeMongoRepository = employeeMongoRepository;
    }

    @Override
    public void saveModel(EmployeeDocument employeeDocument) {
        employeeMongoRepository.save(employeeDocument);
    }

    @Override
    public List<EmployeeDocument> getAll() {
        return employeeMongoRepository.findAll();
    }

    @Override
    public Optional<EmployeeDocument> getById(String id) {
        return employeeMongoRepository.findById(id);
    }

    @Override
    public EmployeeDocument updateModel(String id, EmployeeDocument updatedEmployee) {
        EmployeeDocument existing = employeeMongoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existing.setName(updatedEmployee.getName());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setRole(updatedEmployee.getRole());
        existing.setSalary(updatedEmployee.getSalary());
        existing.setDateOfJoining(updatedEmployee.getDateOfJoining());
        existing.setActive(updatedEmployee.isActive());

        return employeeMongoRepository.save(existing);
    }

    @Override
    public void deleteModel(String id) {
        employeeMongoRepository.deleteById(id);
    }
}
