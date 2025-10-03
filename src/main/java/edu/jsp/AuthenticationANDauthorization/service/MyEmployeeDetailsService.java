package edu.jsp.AuthenticationANDauthorization.service;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import edu.jsp.AuthenticationANDauthorization.entity.Employee;
import edu.jsp.AuthenticationANDauthorization.repository.Employeerepository;



@Service
public class MyEmployeeDetailsService implements UserDetailsService{
	
	

    private final Employeerepository emprepository;

    public MyEmployeeDetailsService(Employeerepository emprepository) {
        this.emprepository = emprepository;
    }
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    Employee emp = emprepository.findByUsername(username);

        if (emp == null) {
            throw new UsernameNotFoundException("User not found");
        }

        return new MyEmployeePrincipal(emp);   
	
	}

}
