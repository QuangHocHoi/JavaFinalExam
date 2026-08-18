package ui.Pages;

import Contraller.BudgetController;
import Contraller.NavigagtionController;
import Lib.Repository;
import Model.SponarShip;
import Model.ContactInfor;
import ui.AppTheme;
import ui.Components.AddSponsorDialog;
import ui.Components.CardPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * Trang Nhà Tài Trợ – hiển thị 3 summary card (số dư, thu, chi) + danh sách nhà tài trợ đã duyệt.
 */
public class SponarShipPage extends JPanel {

    private static final long serialVersionUID = 1L;
    private final Repository<SponarShip> sponRepo;
    private final BudgetController budCtrl;
    private final NavigagtionController nav;
    private final DetailPage detailPage;
    private final JPanel listPanel;

    // Labels trong summary card để update khi refresh
    private JLabel lblBalance, lblIncome, lblOutcome;

    public SponarShipPage(BudgetController budCtrl,
                          Repository<SponarShip> sponRepo,
                          NavigagtionController nav,
                          DetailPage detailPage) {
        this.budCtrl    = budCtrl;
        this.sponRepo   = sponRepo;
        this.nav        = nav;
        this.detailPage = detailPage;

        setBackground(AppTheme.BG);
        setLayout(new BorderLayout());

        // ── Vùng trên: 3 summary card ─────────────────────────────
        JPanel topArea = new JPanel(new BorderLayout());
        topArea.setOpaque(false);
        topArea.setBorder(BorderFactory.createEmptyBorder(16, 24, 0, 24));

        JPanel budgetRow = new JPanel(new GridLayout(1, 3, 12, 0));
        budgetRow.setOpaque(false);

        // Card Số dư
        JPanel cardBalance = makeSummaryCard("Số dư hiện tại", AppTheme.PRIMARY);
        lblBalance = (JLabel) ((JPanel) cardBalance.getComponent(0)).getComponent(0);
        // Card Thu vào
        JPanel cardIncome  = makeSummaryCard("Tổng thu vào", AppTheme.SUCCESS);
        lblIncome  = (JLabel) ((JPanel) cardIncome.getComponent(0)).getComponent(0);
        // Card Chi ra
        JPanel cardOutcome = makeSummaryCard("Tổng chi ra", AppTheme.DANGER);
        lblOutcome = (JLabel) ((JPanel) cardOutcome.getComponent(0)).getComponent(0);

        budgetRow.add(cardBalance);
        budgetRow.add(cardIncome);
        budgetRow.add(cardOutcome);

        topArea.add(budgetRow, BorderLayout.CENTER);

        // Nút Thêm tài trợ
        JButton addBtn = makeAddButton();
        addBtn.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            SponarShip newSponsor = AddSponsorDialog.show(w);
            if (newSponsor != null) {
                sponRepo.add(newSponsor);
                refresh();
            }
        });
        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 8));
        btnBar.setOpaque(false);
        btnBar.add(addBtn);
        topArea.add(btnBar, BorderLayout.SOUTH);

        add(topArea, BorderLayout.NORTH);

        // ── Danh sách ─────────────────────────────────────────────
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(AppTheme.BG);
        listPanel.setBorder(BorderFactory.createEmptyBorder(12, 24, 24, 24));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { refresh(); }
        });
        refresh();
    }

    /** Tạo một summary card gồm: JPanel chứa [JLabel số tiền, JLabel nhãn] */
    private JPanel makeSummaryCard(String label, Color accentColor) {
        CardPanel card = new CardPanel();
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, accentColor),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)
        ));

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JLabel amtLbl = new JLabel("—");
        amtLbl.setFont(new Font("SansSerif", Font.BOLD, 18));
        amtLbl.setForeground(accentColor);

        JLabel nameLbl = new JLabel(label);
        nameLbl.setFont(AppTheme.F_SMALL);
        nameLbl.setForeground(AppTheme.TEXT_SEC);

        inner.add(amtLbl);
        inner.add(Box.createVerticalStrut(4));
        inner.add(nameLbl);

        card.add(inner, BorderLayout.CENTER);
        return card;
    }

    public void refresh() {
        // Cập nhật summary
        lblBalance.setText(AppTheme.formatMoneyFull(budCtrl.getCurrentBalance()));
        lblIncome .setText(AppTheme.formatMoneyFull(budCtrl.getTotalIncome()));
        lblOutcome.setText(AppTheme.formatMoneyFull(budCtrl.getTotalOutCome()));

        listPanel.removeAll();

        List<SponarShip> all = sponRepo.getAll();

        // Tách ra nhà tài trợ đã duyệt và chờ duyệt
        List<SponarShip> accepted = all.stream()
                .filter(s -> SponarShip.STATUS_ACCEPT.equals(s.getStatus()))
                .collect(java.util.stream.Collectors.toList());
        List<SponarShip> pending  = all.stream()
                .filter(s -> SponarShip.STATUS_PENDING.equals(s.getStatus()))
                .collect(java.util.stream.Collectors.toList());

        if (all.isEmpty()) {
            JLabel empty = new JLabel("Chưa có nhà tài trợ nào.", SwingConstants.CENTER);
            empty.setFont(AppTheme.F_BODY);
            empty.setForeground(AppTheme.TEXT_SEC);
            empty.setBorder(BorderFactory.createEmptyBorder(40, 0, 0, 0));
            listPanel.add(empty);
        } else {
            if (!accepted.isEmpty()) {
                listPanel.add(sectionLabel("Nhà tài trợ đã duyệt"));
                listPanel.add(Box.createVerticalStrut(8));
                for (SponarShip sp : accepted) {
                    listPanel.add(buildSponsorCard(sp));
                    listPanel.add(Box.createVerticalStrut(8));
                }
            }
            if (!pending.isEmpty()) {
                listPanel.add(Box.createVerticalStrut(4));
                listPanel.add(sectionLabel("Đang chờ duyệt"));
                listPanel.add(Box.createVerticalStrut(8));
                for (SponarShip sp : pending) {
                    listPanel.add(buildSponsorCard(sp));
                    listPanel.add(Box.createVerticalStrut(8));
                }
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JLabel sectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(AppTheme.F_BOLD);
        lbl.setForeground(AppTheme.TEXT_SEC);
        return lbl;
    }

    private JPanel buildSponsorCard(SponarShip sp) {
        CardPanel card = new CardPanel();
        card.setClickable(true);
        card.setLayout(new BorderLayout(12, 0));
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        // Trái: tên + email/phone
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);

        JLabel name = new JLabel(sp.getName());
        name.setFont(AppTheme.F_BOLD);
        name.setForeground(AppTheme.TEXT);

        // Phụ đề: email • phone
        ContactInfor c = sp.getContactInfor();
        String subText = "";
        if (c != null) {
            String email = nvl(c.getEmail());
            String phone = nvl(c.getPhone());
            subText = ("—".equals(email) ? "" : email)
                    + (!"—".equals(phone) ? "  •  " + phone : "");
        }
        JLabel sub = new JLabel(subText.isBlank() ? nvl(sp.getCondition()) : subText);
        sub.setFont(AppTheme.F_SMALL);
        sub.setForeground(AppTheme.TEXT_SEC);

        info.add(name);
        info.add(Box.createVerticalStrut(4));
        info.add(sub);

        // Phải: số tiền
        JLabel amt = new JLabel(AppTheme.formatMoney(sp.getAmount()));
        amt.setFont(new Font("SansSerif", Font.BOLD, 15));
        amt.setForeground(AppTheme.SUCCESS);

        card.add(info, BorderLayout.CENTER);
        card.add(amt,  BorderLayout.EAST);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) showSponsorDetail(sp);
            }
        });
        return card;
    }

    private void showSponsorDetail(SponarShip sp) {
        LinkedHashMap<String, String> f = new LinkedHashMap<>();
        f.put("Tên tổ chức / cá nhân", sp.getName());
        f.put("Số tiền tài trợ",        AppTheme.formatMoneyFull(sp.getAmount()));
        f.put("Điều kiện",              nvl(sp.getCondition()));
        f.put("Mô tả",                  nvl(sp.getDescription()));
        f.put("Trạng thái",             sp.getStatus());
        ContactInfor c = sp.getContactInfor();
        if (c != null) {
            f.put("Điện thoại", nvl(c.getPhone()));
            f.put("Email",      nvl(c.getEmail()));
            f.put("Ngân hàng",  nvl(c.getBank()));
        }
        detailPage.loadDetail(sp.getName(), f, NavigagtionController.PAGE_SPONSORSHIP);
        nav.navigateTo(NavigagtionController.PAGE_DETAILS);
    }

    private String nvl(String s) { return (s == null || s.isBlank()) ? "—" : s; }

    private JButton makeAddButton() {
        JButton btn = new JButton("+ Thêm tài trợ") {
            private static final long serialVersionUID = 1L;
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setBackground(AppTheme.SUCCESS);
        btn.setForeground(Color.WHITE);
        btn.setFont(AppTheme.F_BOLD);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setOpaque(false); btn.setContentAreaFilled(false);
        btn.setPreferredSize(new Dimension(140, 36));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
