package com.innox.springbootpractice.repository;

import com.innox.springbootpractice.model.mongo.EmployeeDocument;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeMongoRepository extends MongoRepository<EmployeeDocument, String> {
}
