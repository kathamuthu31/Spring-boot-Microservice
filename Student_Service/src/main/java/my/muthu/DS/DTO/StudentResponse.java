package my.muthu.DS.DTO;

public class StudentResponse {
	private Integer studentId;
	public StudentResponse() {
		
	}
	public StudentResponse(Integer studentId, String studentName, String email, DepartmentDTO departmentDTO) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.email = email;
		this.departmentDTO = departmentDTO;
	}
	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public DepartmentDTO getDepartmentDTO() {
		return departmentDTO;
	}
	public void setDepartmentDTO(DepartmentDTO departmentDTO) {
		this.departmentDTO = departmentDTO;
	}
	private String studentName;
	private String email;
	private DepartmentDTO departmentDTO;

}
