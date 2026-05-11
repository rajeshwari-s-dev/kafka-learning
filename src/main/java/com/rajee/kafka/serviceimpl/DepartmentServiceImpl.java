package com.rajee.kafka.serviceimpl;

import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

import com.rajee.kafka.model.Department;
import com.rajee.kafka.producer.DepartmentProducer;
import com.rajee.kafka.repository.DepartmentRepository;
import com.rajee.kafka.service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	private DepartmentRepository departmentRepo;
	private DepartmentProducer departmentProducer;

	public DepartmentServiceImpl(DepartmentRepository departmentRepo, DepartmentProducer departmentProducer) {
		this.departmentRepo = departmentRepo;
		this.departmentProducer = departmentProducer;
	}

	@Override
	public Department saveDepartment(Department department) {
		Department dept = departmentRepo.save(department);

		departmentProducer.sendDepartment(dept);

		return dept;
	}

	@Override
	public List<Department> fetchDepartmentList() {
		return (List<Department>) departmentRepo.findAll();
	}

	@Override
	public Department updateDepartment(Department department, Long departmentId) {

		Department depDB = departmentRepo.findById(departmentId)
				.orElseThrow(() -> new RuntimeException("Department not found"));

		if (Objects.nonNull(department.getDepartmentName()) && !"".equalsIgnoreCase(department.getDepartmentName())) {

			depDB.setDepartmentName(department.getDepartmentName());
		}

		if (Objects.nonNull(department.getDepartmentAddress())
				&& !"".equalsIgnoreCase(department.getDepartmentAddress())) {

			depDB.setDepartmentAddress(department.getDepartmentAddress());
		}

		if (Objects.nonNull(department.getDepartmentCode()) && !"".equalsIgnoreCase(department.getDepartmentCode())) {

			depDB.setDepartmentCode(department.getDepartmentCode());
		}

		departmentProducer.sendDepartment(depDB);

		return departmentRepo.save(depDB);
	}

	@Override
	public void deleteDepartmentById(Long departmentId) {

		departmentProducer.deleteDepartment(departmentId.toString());

		departmentRepo.deleteById(departmentId);
	}

}
