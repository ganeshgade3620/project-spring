package com.innox.springbootpractice.service;

import com.innox.springbootpractice.model.mongo.EmployeeDocument;

import java.util.List;
import java.util.Optional;

public interface EmployeeMongoService {

    void saveModel(EmployeeDocument employeeDocument);

    List<EmployeeDocument> getAll();

    Optional<EmployeeDocument> getById(String id);

    EmployeeDocument updateModel(String id, EmployeeDocument updatedEmployee);

    void deleteModel(String id);
}
