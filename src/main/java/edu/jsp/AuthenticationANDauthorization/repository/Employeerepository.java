package edu.jsp.AuthenticationANDauthorization.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.AuthenticationANDauthorization.entity.Employee;

public interface Employeerepository extends JpaRepository<Employee, Integer> {

	Employee findByUsername(String username);

}
