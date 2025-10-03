package edu.jsp.AuthenticationANDauthorization.exception_handular;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class exception_handular {
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> runtimeException(RuntimeException ex)
	{
		return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<String> nullpointerexception(NullPointerException ex)
	{
		return new ResponseEntity<>("given value in the attribute"+ex.getMessage(),HttpStatus.BAD_REQUEST);
	}
      
	
	
	  @ExceptionHandler(DataIntegrityViolationException.class)
	    public ResponseEntity<String> handleDatabase(DataIntegrityViolationException ex) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body("Duplicate / Invalid Data!");
	    }
	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<String> handleGeneral(Exception ex) {
	        return new ResponseEntity<>("Something went wrong: " + ex.getMessage(),
	                                    HttpStatus.INTERNAL_SERVER_ERROR);
	    }

}
