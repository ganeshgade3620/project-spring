package com.innox.springbootpractice.repository;

import com.innox.springbootpractice.model.EmployeeTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeSqlRepository extends JpaRepository<EmployeeTable, Long> {
}
