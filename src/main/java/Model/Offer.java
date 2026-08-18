package Model;

import java.util.UUID;

/*
 * Lớp chứ thông tin của các đơn đề nghị nhận học bổng
 */
public class Offer {
	public static final String STATUS_PENDING = "PENDING";
	public static final String STATUS_ACCEPT = "ACCEPT";
	public static final String STATUS_REJECT = "REJECT";
	
	private String id;
	private String studentId;
	private String name;
	private String status;
	private String major;
	private String school;
	private double gpa;
	private int conduct;
	private String rewards;
	private String description;
	private double amountOfRequest;
	private ContactInfor contactInfor;
	/*
	 * Hàm khởi tạo 1 ID mới khi có một đơn đề nghiej mới
	 * sử dụng UUID để tự động sinh ID mới
	 * Status mặc định của các offer là PENDING
	 */
	public Offer() {}
	public Offer ( String studentId, String name,
				  String major, String school, double gpa, int conduct, 
				  String rewards, String description, double amountOfRequest, ContactInfor contactInfor) 
	{
		this.id = UUID.randomUUID().toString();
		this.studentId = studentId;
		this.name = name;
		this.status = STATUS_PENDING;
		this.major = major;
		this.school = school;
		this.gpa = gpa;
		this.conduct = conduct;
		this.rewards = rewards;
		this.description = description;
		this.amountOfRequest = amountOfRequest;
		this.contactInfor = contactInfor;
	}
	//Getter and Setter
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMajor() {
		return major;
	}
	public void setMajor(String major) {
		this.major = major;
	}
	public String getSchool() {
		return school;
	}
	public void setSchool(String school) {
		this.school = school;
	}
	public double getGpa() {
		return gpa;
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	public int getConduct() {
		return conduct;
	}
	public void setConduct(int conduct) {
		this.conduct = conduct;
	}
	public String getRewards() {
		return rewards;
	}
	public void setRewards(String rewards) {
		this.rewards = rewards;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public double getAmountOfRequest() {
		return amountOfRequest;
	}
	public void setAmountOfRequest(double amountOfRequest) {
		this.amountOfRequest = amountOfRequest;
	}
	public ContactInfor getContactInfor() {
		return contactInfor;
	}
	public void setContactInfor(ContactInfor contactInfor) {
		this.contactInfor = contactInfor;
	}
	
}
