package my.muthu.DS.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import my.muthu.DS.DTO.DepartmentDTO;


@FeignClient("department-service")
public interface DepartmentClient {
	
	@GetMapping("/departments/{id}")
	public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Integer id) ; 

}
