package ui.Pages;

import Contraller.BudgetController;
import Contraller.NavigagtionController;
import Lib.Repository;
import Model.Bill;
import ui.AppTheme;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.LinkedHashMap;


public class BillPage extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Repository<Bill> billRepo;
	private NavigagtionController nav;
	private BudgetController bgCtrl;
	private DetailPage detailPage;
	
	private DefaultTableModel tableModel;
	private JTable table;
	private static final String[] COLUMNS = {
		"Loại","Người gửi","Người nhận","Số tiền","Thời gian"
	};
	public BillPage (Repository<Bill> billRepo, NavigagtionController nav,
					BudgetController bgCtrl, DetailPage detailPage) {
		this.billRepo = billRepo;
		this.nav = nav;
		this.bgCtrl = bgCtrl;
		this.detailPage = detailPage;
		setBackground(AppTheme.BG);
		setLayout(new BorderLayout());
		//---Bang
		tableModel = new DefaultTableModel(COLUMNS, 0) {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override public boolean isCellEditable(int r, int c) { return false; }
        };
		table = new JTable (tableModel);
		styleTable(table);
		
		JScrollPane scroll = new JScrollPane(table);
		scroll.setBorder(BorderFactory.createEmptyBorder(16,24,24,24));
		scroll.getViewport().setBackground(Color.white);
		scroll.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createEmptyBorder(16,24,24,24),
				BorderFactory.createLineBorder(AppTheme.BORDER)));
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() >= 2) {
					int row = table.getSelectedRow();
					if (row >= 0) {
						showBillDetail(row);
					}
				}
			}
		});
		add(scroll, BorderLayout.CENTER);
        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { refresh(); }
        });
        refresh();
	}
	public void refresh() {
        tableModel.setRowCount(0);
        List<Bill> bills = billRepo.getAll();
        for (int i = bills.size() - 1; i >= 0; i--) {
            Bill b = bills.get(i);
            tableModel.addRow(new Object[]{
                    Bill.TYPE_INCOME.equals(b.getType()) ? "↓ Thu vào" : "↑ Chi ra",
                    b.getSender(),
                    b.getReciver(),
                    AppTheme.formatMoneyFull(b.getAmount()),
                    AppTheme.formatDate(b.getTimeStamp())
            });
        }
    }
	private void showBillDetail (int row) {
		List<Bill> bills =  billRepo.getAll();
		int realIdx = bills.size()-1-row;
		if (realIdx < 0 || realIdx > bills.size()) return;
		Bill b = bills.get(realIdx);
		boolean type = Bill.TYPE_INCOME.equals(b.getType());
		double balance = this.bgCtrl.getCurrentBalance();
		if (type) {
			balance -= b.getAmount();
		}
		else {
			balance += b.getAmount();
		}
        LinkedHashMap<String, String> f = new LinkedHashMap<>();
        f.put("Loại giao dịch",     type ? "Thu vào quỹ" : "Chi ra từ quỹ");
        f.put("Người gửi",          b.getSender());
        f.put("Tài khoản gửi",      nvl(b.getSenderAccount()));
        f.put("Người nhận",         b.getReciver());
        f.put("Tài khoản nhận",     nvl(b.getReciveAccount()));
        f.put("Số tiền",            AppTheme.formatMoneyFull(b.getAmount()));
        f.put("Thời gian",          AppTheme.formatDate(b.getTimeStamp()));
        f.put("Số dư",              AppTheme.formatMoneyFull(balance));
        f.put("Mã giao dịch",       b.getId());

        String title = type ? "Thu từ " + b.getSender() : "Chi cho " + b.getReciver();
        detailPage.loadDetail(title, f,  NavigagtionController.PAGE_BILL);
        nav.navigateTo(NavigagtionController.PAGE_DETAILS);
	}
	//---Style Table=========
	private void styleTable(JTable t) {
		t.setFont(AppTheme.F_BODY);
		t.setRowHeight(44);
		t.setShowGrid(false);
		t.setIntercellSpacing(new Dimension(0,1));
		t.setFillsViewportHeight(true);
		t.setSelectionBackground(AppTheme.PRIMARY_LIGHT);
		t.setSelectionForeground(AppTheme.TEXT);
		t.getTableHeader().setFont(AppTheme.F_BOLD);
		t.getTableHeader().setBackground(AppTheme.BG);
		t.getTableHeader().setForeground(AppTheme.TEXT_SEC);
		t.getTableHeader().setBorder(BorderFactory.createMatteBorder(0,0, 1, 0, AppTheme.BORDER));
		// Chiều rộng cột
		int[] widths = {90,200,200,150,160};
		for (int i=0;i<widths.length;i++) {
			t.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
		}
		// Renderer màu theo loại giao dịch
		 t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
	            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

				@Override
	            public Component getTableCellRendererComponent(
	                    JTable table, Object value, boolean isSelected,
	                    boolean hasFocus, int row, int column) {
	                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
	                setBorder(BorderFactory.createCompoundBorder(
	                        BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xF0F0F0)),
	                        BorderFactory.createEmptyBorder(0, 12, 0, 12)
	                ));
	                if (!isSelected) {
	                    String typeVal = (String) table.getValueAt(row, 0);
	                    if ("↓ Thu vào".equals(typeVal)) {
	                        setBackground(new Color(0xF0FBF4));
	                    } else {
	                        setBackground(new Color(0xFFF5F5));
	                    }
	                    setForeground(AppTheme.TEXT);
	                }
	                // Cột loại: tô màu riêng
	                if (column == 0) {
	                    String typeVal = (String) value;
	                    setForeground(isSelected ? AppTheme.TEXT :
	                            ("↓ Thu vào".equals(typeVal) ? AppTheme.SUCCESS : AppTheme.DANGER));
	                    setFont(AppTheme.F_BOLD);
	                } else if (column == 3) {
	                    setFont(AppTheme.F_BOLD);
	                    if (!isSelected) {
	                        String typeVal = (String) table.getValueAt(row, 0);
	                        setForeground("↓ Thu vào".equals(typeVal) ? AppTheme.SUCCESS : AppTheme.DANGER);
	                    }
	                } else {
	                    setFont(AppTheme.F_BODY);
	                    if (!isSelected) setForeground(AppTheme.TEXT);
	                }
	                return this;
	            }
	        });
	}
	 private String nvl(String s) { return (s == null || s.isBlank()) ? "—" : s; }
}
