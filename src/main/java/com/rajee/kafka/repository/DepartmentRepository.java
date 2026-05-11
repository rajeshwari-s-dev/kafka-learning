package com.rajee.kafka.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.rajee.kafka.model.Department;

@Repository
public interface DepartmentRepository extends CrudRepository<Department, Long> {

}
