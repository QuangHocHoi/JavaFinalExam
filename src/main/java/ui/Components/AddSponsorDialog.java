package ui.Components;

import Model.ContactInfor;
import Model.SponarShip;
import ui.AppTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Dialog nhập thông tin nhà tài trợ mới.
 * Dùng: SponarShip result = AddSponsorDialog.show(parentWindow);
 * Trả về null nếu người dùng hủy.
 */
public class AddSponsorDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private SponarShip result = null;

    // ── Các trường nhập liệu ──────────────────────────────────────
    private final JTextField fName      = field();
    private final JTextField fAmount    = field();
    private final JTextField fCondition = field();
    private final JTextArea  fDesc      = area();
    private final JTextField fPhone     = field();
    private final JTextField fEmail     = field();
    private final JTextField fBank      = field();

    private AddSponsorDialog(Window owner) {
        super(owner, "Thêm nhà tài trợ mới", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(500, 480);
        setLocationRelativeTo(owner);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(AppTheme.CARD);

        // ── Tiêu đề ───────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.SUCCESS);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));
        JLabel title = new JLabel("🏦  Nhà tài trợ mới");
        title.setFont(AppTheme.F_SECTION);
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        // ── Form ──────────────────────────────────────────────────
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.CARD);
        form.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 4, 6, 4);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        int r = 0;
        r = addRow(form, gc, r, "Tên tổ chức / cá nhân *", fName);
        r = addRow(form, gc, r, "Số tiền tài trợ (VNĐ) *", fAmount);
        r = addRow(form, gc, r, "Điều kiện tài trợ",        fCondition);

        // Description
        gc.gridx = 0; gc.gridy = r; gc.weightx = 0.35;
        form.add(label("Mô tả"), gc);
        gc.gridx = 1; gc.weightx = 0.65;
        JScrollPane descScroll = new JScrollPane(fDesc);
        descScroll.setPreferredSize(new Dimension(0, 70));
        descScroll.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER));
        form.add(descScroll, gc);
        r++;

        // Separator
        gc.gridx = 0; gc.gridy = r; gc.gridwidth = 2; gc.insets = new Insets(10, 4, 2, 4);
        JLabel contactTitle = new JLabel("Thông tin liên hệ");
        contactTitle.setFont(AppTheme.F_BOLD);
        contactTitle.setForeground(AppTheme.TEXT_SEC);
        form.add(contactTitle, gc);
        gc.gridwidth = 1; gc.insets = new Insets(6, 4, 6, 4);
        r++;

        r = addRow(form, gc, r, "Số điện thoại *", fPhone);
        r = addRow(form, gc, r, "Email",             fEmail);
        r = addRow(form, gc, r, "Số tài khoản NH",   fBank);

        // ── Footer nút ────────────────────────────────────────────
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setBackground(AppTheme.CARD);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, AppTheme.BORDER),
                new EmptyBorder(14, 20, 14, 20)
        ));
        JButton cancelBtn = makeBtn("Hủy",     AppTheme.BG,     AppTheme.TEXT_SEC);
        JButton saveBtn   = makeBtn("Lưu",     AppTheme.SUCCESS, Color.WHITE);

        cancelBtn.addActionListener(e -> dispose());
        saveBtn  .addActionListener(e -> onSave());

        footer.add(cancelBtn);
        footer.add(saveBtn);

        root.add(header,     BorderLayout.NORTH);
        root.add(form,       BorderLayout.CENTER);
        root.add(footer,     BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void onSave() {
        // Validate
        if (blank(fName) || blank(fAmount) || blank(fPhone)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng điền đầy đủ các trường có dấu *",
                    "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(
                    fAmount.getText().trim().replace(",", "").replace(".", "")
                            .replaceAll("[^\\d]", ""));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Số tiền phải là số hợp lệ! Ví dụ: 50000000",
                    "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0!",
                    "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ContactInfor contact = new ContactInfor(
                fEmail.getText().trim(),
                fPhone.getText().trim(),
                fBank.getText().trim()
        );

        result = new SponarShip(
                fName.getText().trim(),
                amount,
                fCondition.getText().trim(),
                fDesc.getText().trim(),
                contact
        );
        dispose();
    }

    // ── Helpers ───────────────────────────────────────────────────
    private int addRow(JPanel p, GridBagConstraints gc, int row, String labelText, JComponent comp) {
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0.35;
        p.add(label(labelText), gc);
        gc.gridx = 1; gc.weightx = 0.65;
        p.add(comp, gc);
        return row + 1;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(AppTheme.F_BODY);
        l.setForeground(AppTheme.TEXT);
        return l;
    }

    private JTextField field() {
        JTextField tf = new JTextField();
        tf.setFont(AppTheme.F_BODY);
        tf.setPreferredSize(new Dimension(0, 32));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.BORDER),
                BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        return tf;
    }

    private JTextArea area() {
        JTextArea ta = new JTextArea(3, 20);
        ta.setFont(AppTheme.F_BODY);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        return ta;
    }

    private JButton makeBtn(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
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
        btn.setBackground(bg); btn.setForeground(fg);
        btn.setFont(AppTheme.F_BOLD);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setOpaque(false); btn.setContentAreaFilled(false);
        btn.setPreferredSize(new Dimension(100, 36));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private boolean blank(JTextField f) { return f.getText() == null || f.getText().isBlank(); }

    /** Hiển thị dialog, trả về SponarShip mới hoặc null nếu hủy. */
    public static SponarShip show(Window owner) {
        AddSponsorDialog d = new AddSponsorDialog(owner);
        d.setVisible(true);
        return d.result;
    }
}
