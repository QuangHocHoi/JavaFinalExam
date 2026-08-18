package Model;

import java.util.UUID;

/*
 * Lớp đại diện 1 tổ chức hoặc trung tâm đóng góp hb
 */
public class SponarShip {
	public static final String STATUS_PENDING = "PENDING";
	public static final String STATUS_ACCEPT = "ACCEPT";
	public static final String STATUS_REJECT = "REJECT";
	
	private String id;
	private String name;
	private String status;
	private double amount;
	private String condition;
	private String description;
	private ContactInfor contactInfor;
	
	/*
	 * Constructor khởi tạo 1 đối tượng đóng góp
	 * học bổng mới 
	 * khỏi tạo id ngẫu nhiên bằng UUID 
	 * Trạng thái mặc định là PENDING
	 */
	public SponarShip() {}
	public SponarShip( String name, double amount, 
					  String condition, String description, ContactInfor contactInfor) 
	{
		this.id = UUID.randomUUID().toString();
		this.name = name;
		this.status = STATUS_PENDING;
		this.amount = amount;
		this.condition = condition;
		this.description = description;
		this.contactInfor = contactInfor;
	}
	//Getter and Setter
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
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
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public ContactInfor getContactInfor() {
		return contactInfor;
	}
	public void setContactInfor(ContactInfor contactInfor) {
		this.contactInfor = contactInfor;
	}
	
}
