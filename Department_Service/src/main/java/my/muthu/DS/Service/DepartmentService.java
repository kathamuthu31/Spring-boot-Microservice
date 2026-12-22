package my.muthu.DS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import my.muthu.DS.Exception.DepartmentNotFoundException;
import my.muthu.DS.Model.Department;
import my.muthu.DS.Repo.DepartmentRepo;

@Service
public class DepartmentService {
	@Autowired
	private DepartmentRepo repo;

	public List<Department> getDepartment() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	

	public Department getDepartmentByID(Integer id) throws DepartmentNotFoundException  {
		// TODO Auto-generated method stub
		Optional<Department> dep=repo.findById(id);
		if(dep.isEmpty()) {
			throw new DepartmentNotFoundException("Department ID is not found "+id);
		}
		return dep.get();
		
	}



	public ResponseEntity<String> addDepartment(Department dep) {
		// TODO Auto-generated method stub
		repo.save(dep);
		return new ResponseEntity<>("Saved",HttpStatus.CREATED);
	}
	
	
	

}
