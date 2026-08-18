package Model;

import Lib.Util;
/*
 * Lớp ghi lai tại tài chính 
 * Khi duyệt một 1 offer hoặc sponarship
 */
public class Bill {
	public static final String TYPE_INCOME = "INCOME";
	public static final String TYPE_OUTCOME = "OUTCOME";
	
	private String id;
	private String type;
	private String sender;
	private String reciver;
	private String senderAccount;
	private String reciveAccount;
	private double amount;
	private long timeStamp;
	
	public Bill() {}
	/*
	 * Construct khoi tao moi 1 bill
	 * Tự sinh id bằng UITL trong LIB
	 * Tự động sinh time bằng currentTime
	 */
	public Bill( String type, String sender,String reciver,
				String senderAccount, String reciverAccount, double amount)
	{
		this.id = Util.generateShortId();
		this.type = type;
		this.sender = sender;
		this.reciver = reciver;
		this.senderAccount = senderAccount;
		this.reciveAccount = reciverAccount;
		this.amount = amount;
		this.timeStamp = System.currentTimeMillis();
	}
	//Getter and Setter
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	public String getReciver() {
		return reciver;
	}
	public void setReciver(String reciver) {
		this.reciver = reciver;
	}
	public String getSenderAccount() {
		return senderAccount;
	}
	public void setSenderAccount(String senderAccount) {
		this.senderAccount = senderAccount;
	}
	public String getReciveAccount() {
		return reciveAccount;
	}
	public void setReciveAccount(String reciveAccount) {
		this.reciveAccount = reciveAccount;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public long getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(long timeStamp) {
		this.timeStamp = timeStamp;
	}
	
}
