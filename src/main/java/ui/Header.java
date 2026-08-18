package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.*;
@SuppressWarnings("serial")
public class Header extends JPanel {
	private final JLabel titleHeader;
	public Header (String initialTitle) {
		setPreferredSize(new Dimension(0,AppTheme.HEADER_H));
		setBackground(AppTheme.CARD);
		setBorder(BorderFactory.createMatteBorder(0, 0,1, 0, AppTheme.BORDER));
		setLayout(new BorderLayout());
		
		
		titleHeader = new JLabel(initialTitle);
		titleHeader.setFont(AppTheme.F_TITLE);
		titleHeader.setForeground(AppTheme.TEXT);
		titleHeader.setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 24));
		add(titleHeader, BorderLayout.CENTER);
		
	}
	public void setTitle (String text) {
		titleHeader.setText(text);;
	}
}
