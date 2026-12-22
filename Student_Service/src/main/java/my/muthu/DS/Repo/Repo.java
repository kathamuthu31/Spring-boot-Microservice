package my.muthu.DS.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.muthu.DS.Model.Student;

@Repository

public interface Repo extends JpaRepository<Student,Integer>{
	
}