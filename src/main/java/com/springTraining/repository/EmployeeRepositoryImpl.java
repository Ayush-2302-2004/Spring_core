package com.springTraining.repository;
import com.springTraining.model.*;

public class EmployeeRepositoryImpl implements EmployeeRepository {
	
	@Override
	public void saveEmployee(Employee employee) {
		System.out.println("Saving Employee info into database");
		employee.displayEmployee();
		System.out.println("Employee saved succesfully! ");
	}
}
