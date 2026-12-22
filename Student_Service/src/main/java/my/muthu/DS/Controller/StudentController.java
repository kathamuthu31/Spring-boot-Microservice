package my.muthu.DS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import my.muthu.DS.DTO.StudentResponse;
import my.muthu.DS.Model.Student;
import my.muthu.DS.Service.StudentService;

@RestController
@RequestMapping("student")

public class StudentController {
	@Autowired
	StudentService studentService;
	
    @GetMapping
	public ResponseEntity<List<Student>> getAllStudent(){
		return new ResponseEntity<>(studentService.getAllStudent(),HttpStatus.OK);
	}
    
    
    
    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student student){
    	
    	studentService.addStudent(student);
    	return new ResponseEntity<>("The Student  was added ",HttpStatus.ACCEPTED);
    }
    
    @GetMapping("{id}")
    public Student getStudentDetails(@PathVariable Integer id) {
		return studentService.getStudentDetails(id);
    	
    }
    
    
     @GetMapping("/details/{id}")
     public ResponseEntity<StudentResponse> getStudentDetail(@PathVariable Integer id){
    	 
    	 
    	 return  ResponseEntity.ok(studentService.getStudentDetail(id));
    	 
     }
}
