package my.muthu.DS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import my.muthu.DS.DTO.DepartmentDTO;
import my.muthu.DS.DTO.StudentResponse;
import my.muthu.DS.Exception.StudentNotFoundException;
import my.muthu.DS.FeignClient.DepartmentClient;
import my.muthu.DS.Model.Student;
import my.muthu.DS.Repo.Repo;

@Service
public class StudentService {
	@Autowired
	Repo repo;
	@Autowired
	DepartmentClient departmentClient;

	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Student addStudent(Student student) {
		
		// TODO Auto-generated method stub
		
		Integer depaId=student.getDepartmentId();
		departmentClient.getDepartmentById(depaId);
		 
		 return repo.save(student);
		
	}

	public Student getStudentDetails(Integer id) throws StudentNotFoundException{
		// TODO Auto-generated method stub
		Optional<Student> find=repo.findById(id);
		if(find.isEmpty()) {
		throw new StudentNotFoundException("The Student Not Found "+id);
		}
		return find.get();
	}

	public StudentResponse getStudentDetail(Integer id) {
		Student student=getStudentDetails(id);
		StudentResponse studentResponse=new StudentResponse();
		studentResponse.setStudentId(id);
		studentResponse.setStudentName(student.getName());
		studentResponse.setEmail(student.getEmail());
		
		Integer depId=student.getDepartmentId();

		DepartmentDTO departmentDTO=departmentClient.getDepartmentById(depId).getBody();
		studentResponse.setDepartmentDTO(departmentDTO);
		return studentResponse;
	}

}
