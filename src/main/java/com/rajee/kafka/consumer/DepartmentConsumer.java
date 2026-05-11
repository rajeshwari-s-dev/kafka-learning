package com.rajee.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.rajee.kafka.model.Department;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DepartmentConsumer {

	@KafkaListener(topics = "department-create-update-topics", groupId = "department-group")
	public void consumerDepartment(Department department) {

		log.info("Department message received from Kafka");

		log.info("Department Name : {}", department.getDepartmentName());

		log.info("Department Code : {}", department.getDepartmentCode());
	}

	@KafkaListener(topics = "department-delete-topics", groupId = "department-group")
	public void deleteDepartment(String id) {

		log.info("Department message received from Kafka");

		log.info("Delete Department Event Received");

		log.info("Department ID : {}", id);
	}

}
