package com.codingshuttle.anuj.prod_ready_features.prod_ready_features;

import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.clients.EmployeeClient;
import com.codingshuttle.anuj.prod_ready_features.prod_ready_features.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProdReadyFeaturesApplicationTests {

	@Autowired
	EmployeeClient employeeClient;

	@Test
	@Order(3)
	void getAllEmployees(){
		List<EmployeeDTO> allEmployees = employeeClient.getAllEmployees();
		System.out.println(allEmployees);
	}


	@Test
	@Order(2)
	void getEmployeeById(){
		EmployeeDTO employee = employeeClient.getEmployeeById(1L);
		System.out.println(employee);
	}

	@Test
	@Order(1)
	void createEmployee(){
		EmployeeDTO employeeDTO = new EmployeeDTO(null, "sourabh","sourabh@gmail.com", 23,41000.0,
				LocalDate.of(2025,7,1),true);
		EmployeeDTO employee = employeeClient.createEmployee(employeeDTO);
		System.out.println(employee);
	}

}
