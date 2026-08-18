package Model;

/*
 * Lớp bổ sung thông tin thêm cho các 
 * đối tượng cấp học bổng và người cấp
 */
public class ContactInfor {
	private String email;
	private String phone;
	private String bank;
	
	public ContactInfor() {}
	public ContactInfor (String email,String phone, String bank)
	{
		this.email = email;
		this.phone = phone;
		this.bank = bank;
	}
	//Getter and Setter
	public String getEmail()
	{
		return this.email;
	}
	public String getPhone()
	{
		return this.phone;
	}
	public String getBank()
	{
		return this.bank;
	}
	public void setEmail(String email) 
	{
		this.email = email;
	}
	public void setPhone(String phone)
	{
		this.phone = phone;
	}
	public void setBank (String bank) 
	{
		this.bank = bank;
	}
}
