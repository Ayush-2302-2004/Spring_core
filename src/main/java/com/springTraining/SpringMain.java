package com.springTraining;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springTraining.model.*;
import com.springTraining.service.*;


public class SpringMain {
	public static void main(String[] args) {
		//Load IoC container
		try(ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("applicationContext.xml")) {
			//Retrieve employeeService bean
			EmployeeService service = context.getBean("employeeService",EmployeeService.class);
		
			//Create Employee data
			Employee employee = new Employee(11, "Amol", 25000, "Pune", 22);
			
			//Call service method
			service.registerEmployee(employee);
		} catch (Exception e) {
			// TODO: handle exception
			
			e.printStackTrace();
		}
	}

}
