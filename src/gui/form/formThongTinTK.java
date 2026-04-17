package gui.form;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import dao.NhanVienDAO;
import dao.TaiKhoanDAO;
import entity.NhanVien;
import entity.TaiKhoan;

public class formThongTinTK extends JPanel {

    private TaiKhoan taiKhoan;
    private NhanVienDAO nvDAO;
    private TaiKhoanDAO tkDAO;

    // Thông tin hiển thị
    private JLabel lblTenDangNhap;
    private JLabel lblVaiTro;
    private JLabel lblTrangThai;
    private JLabel lblMaNV;
    private JLabel lblTenNV;
    private JLabel lblChucVu;
    private JLabel lblSoDienThoai;
    private JLabel lblEmail;

    // Đổi mật khẩu
    private JPasswordField txtMatKhauCu;
    private JPasswordField txtMatKhauMoi;
    private JPasswordField txtXacNhanMatKhau;
    private JButton btnDoiMatKhau;
    private JButton btnHuy;

    public formThongTinTK(TaiKhoan tk) {
        this.taiKhoan = tk;
        this.nvDAO = new NhanVienDAO();
        this.tkDAO = new TaiKhoanDAO();
        initComponents();
    }

    private void initComponents() {
        setBackground(new Color(230, 245, 245));
        setBorder(new LineBorder(new Color(230, 245, 245), 6, true));
        setLayout(new BorderLayout(0, 15));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 153, 153));
        headerPanel.setPreferredSize(new Dimension(1130, 70));
        headerPanel.setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("THÔNG TIN TÀI KHOẢN");
        lblTitle.setFont(new Font("Roboto", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Center: 2 panels side by side
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        centerPanel.setBackground(new Color(230, 245, 245));
        centerPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        centerPanel.add(createInfoPanel());
        centerPanel.add(createChangePasswordPanel());

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Panel hiển thị thông tin tài khoản và nhân viên
     */
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 230, 230), 2, true),
            new EmptyBorder(25, 30, 25, 30)
        ));

        // Title
        JLabel lblPanelTitle = new JLabel("Thông tin cá nhân");
        lblPanelTitle.setFont(new Font("Roboto", Font.BOLD, 20));
        lblPanelTitle.setForeground(new Color(0, 153, 153));
        lblPanelTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(lblPanelTitle, BorderLayout.NORTH);

        // Info grid
        JPanel infoGrid = new JPanel(new GridBagLayout());
        infoGrid.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 15);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Roboto", Font.BOLD, 14);
        Font valueFont = new Font("Roboto", Font.PLAIN, 14);

        // Load nhân viên data
        String tenNV = "N/A", chucVu = "N/A", soDienThoai = "N/A", email = "N/A", maNV = "N/A";
        if (taiKhoan.getNhanVien() != null) {
            maNV = taiKhoan.getNhanVien().getMaNV();
            try {
                NhanVien nv = nvDAO.getNhanVienTheoMa(maNV);
                if (nv != null) {
                    tenNV = nv.getTenNV();
                    chucVu = nv.getChucVu();
                    soDienThoai = nv.getSoDienThoai();
                    email = nv.getEmail();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // --- Thông tin tài khoản ---
        int row = 0;

        addInfoRow(infoGrid, gbc, row++, "Tên đăng nhập:", taiKhoan.getTenDangNhap(), labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Vai trò:", taiKhoan.getVaiTro(), labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Trạng thái:", taiKhoan.getTrangThai(), labelFont, valueFont);

        // Separator
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 15, 5);
        JSeparator sep = new JSeparator();
        infoGrid.add(sep, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 5, 10, 15);

        // --- Thông tin nhân viên ---
        addInfoRow(infoGrid, gbc, row++, "Mã nhân viên:", maNV, labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Họ tên:", tenNV, labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Chức vụ:", chucVu, labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Số điện thoại:", soDienThoai, labelFont, valueFont);
        addInfoRow(infoGrid, gbc, row++, "Email:", email, labelFont, valueFont);

        panel.add(infoGrid, BorderLayout.CENTER);
        return panel;
    }

    private void addInfoRow(JPanel panel, GridBagConstraints gbc, int row,
                            String label, String value, Font labelFont, Font valueFont) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.3;
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(labelFont);
        lblLabel.setForeground(new Color(80, 80, 80));
        panel.add(lblLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JLabel lblValue = new JLabel(value != null ? value : "N/A");
        lblValue.setFont(valueFont);
        lblValue.setForeground(new Color(40, 40, 40));
        panel.add(lblValue, gbc);
    }

    /**
     * Panel đổi mật khẩu
     */
    private JPanel createChangePasswordPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 230, 230), 2, true),
            new EmptyBorder(25, 30, 25, 30)
        ));

        // Title
        JLabel lblPanelTitle = new JLabel("Đổi mật khẩu");
        lblPanelTitle.setFont(new Font("Roboto", Font.BOLD, 20));
        lblPanelTitle.setForeground(new Color(0, 153, 153));
        lblPanelTitle.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(lblPanelTitle, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 5, 12, 5);

        Font labelFont = new Font("Roboto", Font.PLAIN, 14);

        // Mật khẩu cũ
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        JLabel lbl1 = new JLabel("Mật khẩu hiện tại: *");
        lbl1.setFont(labelFont);
        formPanel.add(lbl1, gbc);

        gbc.gridx = 1; gbc.weightx = 0.7;
        txtMatKhauCu = new JPasswordField();
        txtMatKhauCu.setFont(labelFont);
        txtMatKhauCu.setPreferredSize(new Dimension(300, 38));
        txtMatKhauCu.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(txtMatKhauCu, gbc);

        // Mật khẩu mới
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        JLabel lbl2 = new JLabel("Mật khẩu mới: *");
        lbl2.setFont(labelFont);
        formPanel.add(lbl2, gbc);

        gbc.gridx = 1; gbc.weightx = 0.7;
        txtMatKhauMoi = new JPasswordField();
        txtMatKhauMoi.setFont(labelFont);
        txtMatKhauMoi.setPreferredSize(new Dimension(300, 38));
        txtMatKhauMoi.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(txtMatKhauMoi, gbc);

        // Xác nhận mật khẩu
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        JLabel lbl3 = new JLabel("Xác nhận mật khẩu: *");
        lbl3.setFont(labelFont);
        formPanel.add(lbl3, gbc);

        gbc.gridx = 1; gbc.weightx = 0.7;
        txtXacNhanMatKhau = new JPasswordField();
        txtXacNhanMatKhau.setFont(labelFont);
        txtXacNhanMatKhau.setPreferredSize(new Dimension(300, 38));
        txtXacNhanMatKhau.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(txtXacNhanMatKhau, gbc);

        // Ghi chú mật khẩu
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 5, 15, 5);
        JLabel lblNote = new JLabel("<html><i>Mật khẩu phải trên 6 ký tự, bao gồm: chữ cái, số, ký tự đặc biệt</i></html>");
        lblNote.setFont(new Font("Roboto", Font.ITALIC, 12));
        lblNote.setForeground(new Color(150, 150, 150));
        formPanel.add(lblNote, gbc);

        // Buttons
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setBackground(Color.WHITE);

        btnDoiMatKhau = new JButton("ĐỔI MẬT KHẨU");
        btnDoiMatKhau.setFont(new Font("Roboto", Font.BOLD, 14));
        btnDoiMatKhau.setPreferredSize(new Dimension(180, 40));
        btnDoiMatKhau.setBackground(new Color(0, 153, 153));
        btnDoiMatKhau.setForeground(Color.WHITE);
        btnDoiMatKhau.setFocusPainted(false);
        btnDoiMatKhau.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDoiMatKhau.setBorder(new LineBorder(new Color(0, 153, 153), 2, true));
        btnDoiMatKhau.addActionListener(e -> xuLyDoiMatKhau());

        btnHuy = new JButton("HỦY");
        btnHuy.setFont(new Font("Roboto", Font.BOLD, 14));
        btnHuy.setPreferredSize(new Dimension(120, 40));
        btnHuy.setBackground(Color.WHITE);
        btnHuy.setForeground(new Color(100, 100, 100));
        btnHuy.setFocusPainted(false);
        btnHuy.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnHuy.setBorder(new LineBorder(new Color(200, 200, 200), 2, true));
        btnHuy.addActionListener(e -> lamMoiForm());

        btnPanel.add(btnDoiMatKhau);
        btnPanel.add(btnHuy);
        formPanel.add(btnPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }

    private void xuLyDoiMatKhau() {
        String matKhauCu = new String(txtMatKhauCu.getPassword()).trim();
        String matKhauMoi = new String(txtMatKhauMoi.getPassword()).trim();
        String xacNhan = new String(txtXacNhanMatKhau.getPassword()).trim();

        // Validate
        if (matKhauCu.isEmpty() || matKhauMoi.isEmpty() || xacNhan.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Vui lòng nhập đầy đủ các trường!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Kiểm tra mật khẩu cũ
        if (!matKhauCu.equals(taiKhoan.getMatKhau())) {
            JOptionPane.showMessageDialog(this,
                "Mật khẩu hiện tại không đúng!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtMatKhauCu.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu mới khác mật khẩu cũ
        if (matKhauMoi.equals(matKhauCu)) {
            JOptionPane.showMessageDialog(this,
                "Mật khẩu mới phải khác mật khẩu hiện tại!",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            txtMatKhauMoi.requestFocus();
            return;
        }

        // Kiểm tra xác nhận mật khẩu
        if (!matKhauMoi.equals(xacNhan)) {
            JOptionPane.showMessageDialog(this,
                "Mật khẩu xác nhận không khớp!",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtXacNhanMatKhau.requestFocus();
            return;
        }

        // Validate theo regex
        if (!matKhauMoi.matches(TaiKhoan.REGEX_MAT_KHAU)) {
            JOptionPane.showMessageDialog(this,
                "Mật khẩu phải trên 6 ký tự, bao gồm: chữ cái, số, ký tự đặc biệt (@$!%*#?&)",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            txtMatKhauMoi.requestFocus();
            return;
        }

        // Thực hiện đổi mật khẩu
        try {
            boolean result = tkDAO.doiMatKhau(taiKhoan.getTenDangNhap(), matKhauMoi);
            if (result) {
                // Cập nhật object taiKhoan trong bộ nhớ
                taiKhoan.setMatKhau(matKhauMoi);
                JOptionPane.showMessageDialog(this,
                    "Đổi mật khẩu thành công!",
                    "Thành công", JOptionPane.INFORMATION_MESSAGE);
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Đổi mật khẩu thất bại!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Lỗi hệ thống: " + ex.getMessage(),
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void lamMoiForm() {
        txtMatKhauCu.setText("");
        txtMatKhauMoi.setText("");
        txtXacNhanMatKhau.setText("");
    }
}
