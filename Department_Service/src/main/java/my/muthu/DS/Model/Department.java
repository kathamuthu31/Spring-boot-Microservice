package my.muthu.DS.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer departmentId;
	public Department() {
		
	}
	
	
	public Department(Integer departmentId, String deparmentName, String hOD, String location,
			Boolean isNbaAccredited) {
		super();
		this.departmentId = departmentId;
		this.deparmentName = deparmentName;
		HOD = hOD;
		this.location = location;
		this.isNbaAccredited = isNbaAccredited;
	}
	public Integer getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}
	public String getDeparmentName() {
		return deparmentName;
	}
	public void setDeparmentName(String deparmentName) {
		this.deparmentName = deparmentName;
	}
	public String getHOD() {
		return HOD;
	}
	public void setHOD(String hOD) {
		HOD = hOD;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Boolean getIsNbaAccredited() {
		return isNbaAccredited;
	}
	public void setIsNbaAccredited(Boolean isNbaAccredited) {
		this.isNbaAccredited = isNbaAccredited;
	}
	private String deparmentName;
	private String HOD;
	private String location;
	private Boolean isNbaAccredited;

}
