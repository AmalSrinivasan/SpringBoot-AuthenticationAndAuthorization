package edu.jsp.AuthenticationANDauthorization.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.jsp.AuthenticationANDauthorization.model.EmployeeDTO;
import edu.jsp.AuthenticationANDauthorization.service.Employeeservice;


@RestController
public class controller {
	
	@Autowired
	Employeeservice empser;
	
	@PostMapping("admin/saveemp")
	public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO emp)
	{
		return empser.saveEmployee(emp);
	}
	
	  @GetMapping("getemp")
	   public EmployeeDTO getbyid(@RequestParam int id)
	   {
		   return empser.getbyid(id);
	   }
	   
	   @GetMapping("getallemp")
	   public List<EmployeeDTO> getall()
	   {
		   return empser.getall();
	   }
	   
	   @DeleteMapping("user/deletebyidemp")
	   public String deletebyid(int id)
	   {
		   empser.deletebyid(id);
		   return "deleted successfully";
	   }
		
	   @DeleteMapping("admin/deleteallemp")
	   public String deleteall()
	   {
		   empser.deleteall();
		   return "deleted all details";
	   }

	   @PutMapping("user/updateemp/{id}")
	   public EmployeeDTO update( @PathVariable int id ,@RequestBody EmployeeDTO dto)
	   {
		  return empser.update(id, dto);
		   
	   }
	   
	

}
 