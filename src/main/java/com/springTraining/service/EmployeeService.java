package com.springTraining.service;
import com.springTraining.model.*;
import com.springTraining.repository.*;

public class EmployeeService {
			private EmployeeRepository employeeRepository;
			
			//Constructor injection
			public EmployeeService(EmployeeRepository employeeRepository) {
				super();
				this.employeeRepository=employeeRepository;
			}
			public void registerEmployee(Employee employee ) {
				System.out.println("Employee registration started...");
				employeeRepository.saveEmployee(employee);
				System.out.println("Employee registration completed");
			}
}
