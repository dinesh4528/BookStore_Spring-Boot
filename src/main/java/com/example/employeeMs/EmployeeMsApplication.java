package com.example.employeeMs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.employeeMs.entity.Employee;
import com.example.employeeMs.repository.EmployeeRepository;

@SpringBootApplication
public class EmployeeMsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeMsApplication.class, args);
	}

	@Autowired
	private EmployeeRepository empolyeeRepository ;
	
	@Override
	public void run(String... args) throws Exception {
		
//		Employee employe=new Employee();
//		employe.setFirstName("Dinesh");
//		employe.setLastName("Reddy");
//		employe.setEmail("dinesh4528@gmail.com");
//		empolyeeRepository.save(employe);
//		
//		Employee employe1=new Employee();
//		employe1.setFirstName("Aarizah");
//		employe1.setLastName("shaik");
//		employe1.setEmail("shaik4528@gmail.com");
//		empolyeeRepository.save(employe1);

	}

}
