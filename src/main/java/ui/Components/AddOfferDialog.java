package ui.Components;

import Model.ContactInfor;
import Model.Offer;
import ui.AppTheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * Dialog nhập thông tin đơn học bổng mới.
 * Dùng: Offer result = AddOfferDialog.show(parentWindow);
 * Trả về null nếu người dùng hủy.
 */
public class AddOfferDialog extends JDialog {

    private static final long serialVersionUID = 1L;
    private Offer result = null;

    // ── Các trường nhập liệu ──────────────────────────────────────
    private final JTextField fStudentId    = field();
    private final JTextField fName         = field();
    private final JTextField fMajor        = field();
    private final JTextField fSchool       = field();
    private final JTextField fGpa          = field();
    private final JTextField fConduct      = field();
    private final JTextField fRewards      = field();
    private final JTextArea  fDescription  = area();
    private final JTextField fAmount       = field();
    private final JTextField fPhone        = field();
    private final JTextField fEmail        = field();
    private final JTextField fBank         = field();

    private AddOfferDialog(Window owner) {
        super(owner, "Thêm đơn học bổng mới", ModalityType.APPLICATION_MODAL);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(520, 620);
        setLocationRelativeTo(owner);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(AppTheme.CARD);

        // ── Tiêu đề ───────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.PRIMARY);
        header.setBorder(new EmptyBorder(16, 24, 16, 24));
        JLabel title = new JLabel("📋  Đơn xin học bổng mới");
        title.setFont(AppTheme.F_SECTION);
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        // ── Form ──────────────────────────────────────────────────
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.CARD);
        form.setBorder(new EmptyBorder(20, 24, 12, 24));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5, 4, 5, 4);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        int r = 0;
        r = addRow(form, gc, r, "MSSV *",             fStudentId);
        r = addRow(form, gc, r, "Họ và tên *",         fName);
        r = addRow(form, gc, r, "Lớp / Chuyên ngành *", fMajor);
        r = addRow(form, gc, r, "Trường *",             fSchool);
        r = addRow(form, gc, r, "GPA (0.0 – 4.0) *",   fGpa);
        r = addRow(form, gc, r, "Điểm rèn luyện *",    fConduct);
        r = addRow(form, gc, r, "Giải thưởng",          fRewards);

        // Description (textarea)
        gc.gridx = 0; gc.gridy = r; gc.weightx = 0.35;
        form.add(label("Mô tả"), gc);
        gc.gridx = 1; gc.weightx = 0.65;
        JScrollPane descScroll = new JScrollPane(fDescription);
        descScroll.setPreferredSize(new Dimension(0, 60));
        descScroll.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER));
        form.add(descScroll, gc);
        r++;

        r = addRow(form, gc, r, "Số tiền yêu cầu (VNĐ) *", fAmount);

        // Separator
        gc.gridx = 0; gc.gridy = r; gc.gridwidth = 2; gc.insets = new Insets(10, 4, 2, 4);
        JLabel contactTitle = new JLabel("Thông tin liên hệ");
        contactTitle.setFont(AppTheme.F_BOLD);
        contactTitle.setForeground(AppTheme.TEXT_SEC);
        form.add(contactTitle, gc);
        gc.gridwidth = 1; gc.insets = new Insets(5, 4, 5, 4);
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
        JButton cancelBtn = makeBtn("Hủy",     AppTheme.BG,      AppTheme.TEXT_SEC);
        JButton saveBtn   = makeBtn("Lưu đơn", AppTheme.PRIMARY,  Color.WHITE);

        cancelBtn.addActionListener(e -> dispose());
        saveBtn  .addActionListener(e -> onSave());

        footer.add(cancelBtn);
        footer.add(saveBtn);

        JScrollPane formScroll = new JScrollPane(form);
        formScroll.setBorder(null);
        formScroll.getVerticalScrollBar().setUnitIncrement(12);

        root.add(header,     BorderLayout.NORTH);
        root.add(formScroll, BorderLayout.CENTER);
        root.add(footer,     BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void onSave() {
        // ── Validate bắt buộc ────────────────────────────────────
        if (blank(fStudentId) || blank(fName) || blank(fMajor) ||
                blank(fSchool) || blank(fGpa) || blank(fConduct) ||
                blank(fAmount) || blank(fPhone)) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng điền đầy đủ các trường có dấu *",
                    "Thiếu thông tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double gpa, amount;
        int conduct;
        try {
            gpa     = Double.parseDouble(fGpa.getText().trim().replace(",", "."));
            conduct = Integer.parseInt(fConduct.getText().trim());
            amount  = Double.parseDouble(fAmount.getText().trim().replace(",", "").replace(".", ""));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "GPA, Điểm rèn luyện và Số tiền phải là số hợp lệ!",
                    "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (gpa < 0 || gpa > 4.0) {
            JOptionPane.showMessageDialog(this, "GPA phải từ 0.0 đến 4.0!", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (conduct < 0 || conduct > 100) {
            JOptionPane.showMessageDialog(this, "Điểm rèn luyện phải từ 0 đến 100!", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Số tiền phải lớn hơn 0!", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ContactInfor contact = new ContactInfor(
                fEmail.getText().trim(),
                fPhone.getText().trim(),
                fBank.getText().trim()
        );

        result = new Offer(
                fStudentId.getText().trim(),
                fName.getText().trim(),
                fMajor.getText().trim(),
                fSchool.getText().trim(),
                gpa, conduct,
                fRewards.getText().trim(),
                fDescription.getText().trim(),
                amount,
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
        btn.setPreferredSize(new Dimension(110, 36));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private boolean blank(JTextField f) { return f.getText() == null || f.getText().isBlank(); }

    /** Hiển thị dialog, trả về Offer mới hoặc null nếu hủy. */
    public static Offer show(Window owner) {
        AddOfferDialog d = new AddOfferDialog(owner);
        d.setVisible(true);
        return d.result;
    }
}
