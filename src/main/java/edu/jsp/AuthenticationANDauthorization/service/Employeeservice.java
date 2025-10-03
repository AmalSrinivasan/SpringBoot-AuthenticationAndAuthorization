package edu.jsp.AuthenticationANDauthorization.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import edu.jsp.AuthenticationANDauthorization.entity.Employee;
import edu.jsp.AuthenticationANDauthorization.model.EmployeeDTO;
import edu.jsp.AuthenticationANDauthorization.repository.Employeerepository;


@Service
public class Employeeservice {
	@Autowired
	Employeerepository emprepository;
	@Autowired
	ModelMapper moma;
	
	  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	///***saveEmployee***///
	
	public EmployeeDTO saveEmployee(EmployeeDTO empDTO)
	{
		empDTO.setPassword(encoder.encode(empDTO.getPassword()));
		
		Employee emp=moma.map(empDTO, Employee.class);
		Employee save=emprepository.save(emp);
		return moma.map(save, EmployeeDTO.class);
	}
	
	///getbyEmployeeid///
	
	public EmployeeDTO getbyid(int id)
	{
		Employee get=emprepository.findById(id).orElseThrow();
		return  moma.map(get,EmployeeDTO.class);
	}
	
	public List<EmployeeDTO> getall()
	{
		List<Employee> emp=emprepository.findAll();
		
		return  emp.stream().map(Employee->moma.map(emp,EmployeeDTO.class)).toList();
	}
	
	public void deletebyid(int id)
	{
		emprepository.deleteById(id);
	
	}
	
	public void deleteall()
	{
		emprepository.deleteAll();
	}
	
	public EmployeeDTO update(int id ,EmployeeDTO dto)
	{   
		Employee emp=emprepository.findById(id).orElseThrow();
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		Employee update=emprepository.save(emp);
		
		return moma.map(update, EmployeeDTO.class);
	}
	

}
