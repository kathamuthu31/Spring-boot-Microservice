package my.muthu.DS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import my.muthu.DS.Exception.DepartmentNotFoundException;
import my.muthu.DS.Model.Department;
import my.muthu.DS.Service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	
	@Autowired
	private DepartmentService depService;
	
	
	//@Autowired only for load balancing which instances calling by client at a time using Round Robin algorithem;
	//private Environment environment;
	
	
	
	@GetMapping
	public ResponseEntity<List<Department>> getDepartment(){
		
	return new ResponseEntity<>(depService.getDepartment(),HttpStatus.OK);	
	}
	@GetMapping("/{id}")
	public Department getDepartmentById(@PathVariable Integer id) throws DepartmentNotFoundException    {
		//System.out.println(environment.getProperty("local.server.port"));
		return  depService.getDepartmentByID(id);
	}
	@PostMapping
	public ResponseEntity<String> addDepartment(@RequestBody Department dep ) {
		return depService.addDepartment(dep);
		
	}
	
}
