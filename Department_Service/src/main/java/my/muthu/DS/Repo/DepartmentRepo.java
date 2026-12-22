package my.muthu.DS.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.muthu.DS.Model.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Integer> {

}
