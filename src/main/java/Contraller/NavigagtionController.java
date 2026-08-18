package Contraller;

import java.awt.CardLayout;

import javax.swing.JPanel;

public class NavigagtionController {
	public static final String PAGE_REQUEST = "Request";
	public static final String PAGE_SPONSORSHIP = "Sposorship";
	public static final String PAGE_STUDENTS = "STUDENTS";
	public static final String PAGE_BILL = "Bill";
	public static final String PAGE_DETAILS = "Details";
	
	private JPanel contentPage;
	private CardLayout cardlayout;
	public NavigagtionController(JPanel contentPage, CardLayout cardlayout) {
		this.contentPage = contentPage;
		this.cardlayout = cardlayout;
	}
	
	public void registerPage (JPanel page, String request) {
		contentPage.add(page,request);
	}
	public void navigateTo(String requset) {
		cardlayout.show(contentPage, requset);
	}
	
}
