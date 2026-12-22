package my.muthu.DS.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import feign.FeignException;

@RestControllerAdvice
public class RestExceptionHandler {
	@ExceptionHandler(value = StudentNotFoundException.class)
	
	public ResponseEntity ExceptionHanddler(StudentNotFoundException e) {
		
		return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	
	
	/*@ExceptionHandler(value = FeignException.NotFound.class)
	
public ResponseEntity handleFeignNotFoundExceptionHanddler(FeignException.NotFound e) {
		
		return new ResponseEntity<>(e.contentUTF8(),HttpStatus.valueOf(e.status()));
	}*/
	
	//common exception in feign
	
	@ExceptionHandler(value = FeignException.class)
	
	public ResponseEntity handleFeignNotFoundExceptionHanddler(FeignException e) {
			
			return new ResponseEntity<>("Something want wrong",HttpStatus.valueOf(e.status()));
		}

}
