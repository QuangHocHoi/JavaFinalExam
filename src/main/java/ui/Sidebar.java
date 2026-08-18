package ui;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import Contraller.NavigagtionController;
/**
 * Sidebar điều hướng bên trái.
 * Mỗi nav item là một JPanel tự vẽ, hiển thị icon text + label.
 * Khi click: chuyển trang qua NavigationController và cập nhật Header.
 */
@SuppressWarnings("serial")
public class Sidebar extends JPanel {
	public final NavigagtionController nav;
	public final Header header;
	public final List<NavItem> navItems = new ArrayList<>();
	public Sidebar(NavigagtionController nav, Header header) {
		this.nav = nav;
		this.header = header;
		setPreferredSize(new Dimension(AppTheme.SIDEBAR_W,0));
		setBackground(AppTheme.SIDEBAR_BG);
		setLayout(new BorderLayout());
		
		JPanel topPanel = new JPanel();
		topPanel.setOpaque(false);
		topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
		//------------------------------------Logo----------------
		JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,20,0));
		logoPanel.setOpaque(false);
		logoPanel.setPreferredSize(new Dimension(AppTheme.SIDEBAR_W,72));
		logoPanel.setMaximumSize(new Dimension(AppTheme.SIDEBAR_W,72));
		
		topPanel.add(Box.createVerticalStrut(18));
		topPanel.add(logoPanel);
		topPanel.add(Box.createVerticalStrut(6));

		// Logo icon + tên
		JLabel iconLogo = new JLabel("\uD83C\uDF93");
		iconLogo.setFont(new Font("SansSerif", Font.BOLD, 22));
		iconLogo.setForeground(Color.WHITE);
		JLabel titleLogo = new JLabel("ThanhBinh");
		titleLogo.setFont(AppTheme.F_LOGO);
		titleLogo.setForeground(Color.WHITE);
		logoPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 16, 18));
		logoPanel.add(iconLogo);
		logoPanel.add(titleLogo);

		// Separator line dưới logo
		JSeparator sep = new JSeparator();
		sep.setForeground(new Color(255,255,255,30));
		sep.setMaximumSize(new Dimension(AppTheme.SIDEBAR_W - 32, 1));
		topPanel.add(sep);
		topPanel.add(Box.createVerticalStrut(8));

		 // ── Nav items ─────────────────────────────────────────────
		addNavItem(topPanel, "\uD83D\uDCCB", "Yêu Cầu",     NavigagtionController.PAGE_REQUEST,     true);
		addNavItem(topPanel, "\uD83C\uDFE6", "Nhà Tài Trợ", NavigagtionController.PAGE_SPONSORSHIP, false);
		addNavItem(topPanel, "\uD83C\uDF93", "Sinh Viên",    NavigagtionController.PAGE_STUDENTS,       false);
		addNavItem(topPanel, "\uD83D\uDCC4", "Hóa Đơn",     NavigagtionController.PAGE_BILL,        false);

		add(topPanel, BorderLayout.NORTH);
	}
	private void addNavItem (JPanel parent, String logo, String label, String card, boolean select) {
		NavItem item = new NavItem(logo,label,card,select);
		navItems.add(item);
		parent.add(item);
		parent.add(Box.createVerticalStrut(6));
	}
	private class NavItem extends JPanel {
		private boolean active;
		private boolean hovered;
		@SuppressWarnings("unused")
		private final String card;
		public NavItem(String logo, String label,String card, boolean active) {
			this.card = card;
			this.active= active;
			setOpaque(false);
			setPreferredSize(new Dimension(AppTheme.SIDEBAR_W,46));
			setMinimumSize(new Dimension(AppTheme.SIDEBAR_W,46));
			setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			setLayout(new FlowLayout(FlowLayout.LEFT,30,10));
			
			JLabel iconLbl = new JLabel(logo);
			JLabel textLbl = new JLabel(label);
			 iconLbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
	            textLbl.setFont(AppTheme.F_NAV);
	            updateColors(iconLbl, textLbl);

	            add(iconLbl);
	            add(textLbl);
	        addMouseListener (new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                @Override public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                @Override public void mouseClicked(MouseEvent e) {
                    for (NavItem ni : navItems) ni.setActive(false);
                    setActive(true);
                    nav.navigateTo(card);
                    header.setTitle(label);
                }
	        });
		}
        private void updateColors(JLabel icon, JLabel text) {
            Color c = active ? AppTheme.SIDEBAR_ACTTEXT : AppTheme.SIDEBAR_TEXT;
            icon.setForeground(c);
            text.setForeground(c);
        }

        public void setActive(boolean active) {
            this.active = active;
            // Update child label colors
            for (Component c : getComponents()) {
                if (c instanceof JLabel lbl) {
                    lbl.setForeground(active ? AppTheme.SIDEBAR_ACTTEXT : AppTheme.SIDEBAR_TEXT);
                }
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (active) {
                g2.setColor(AppTheme.SIDEBAR_ACT);
                g2.fillRoundRect(10, 2, getWidth() - 20, getHeight() - 4, 10, 10);
            } else if (hovered) {
                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillRoundRect(10, 2, getWidth() - 20, getHeight() - 4, 10, 10);
            }

            g2.dispose();
            super.paintComponent(g);
        }
	}
}

