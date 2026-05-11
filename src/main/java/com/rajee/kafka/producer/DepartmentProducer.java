package com.rajee.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.rajee.kafka.model.Department;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DepartmentProducer {

	private final KafkaTemplate<String, Object> kafkaTemplate;

	public DepartmentProducer(KafkaTemplate<String, Object> kafkaTemplate) {

		this.kafkaTemplate = kafkaTemplate;
	}

	public void sendDepartment(Department department) {

		kafkaTemplate.send("department-create-update-topics", department);

		log.info("Department sent to Kafka - By producer");
	}

	public void deleteDepartment(String departmentId) {

		kafkaTemplate.send("department-delete-topics", departmentId);

		log.info("Department sent to Kafka - By producer");
	}
}
