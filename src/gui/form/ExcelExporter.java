package gui.form;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 * Tiện ích xuất dữ liệu từ JTable ra file CSV/Excel
 */
public class ExcelExporter {

    /**
     * Xuất dữ liệu từ bảng ra file CSV (mở được bằng Excel)
     * @param parent - Component cha để hiển thị dialog
     * @param tableModel - Model chứa dữ liệu bảng
     * @param defaultFileName - Tên file mặc định
     */
    public static void exportToCSV(JPanel parent, DefaultTableModel tableModel, String defaultFileName) {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(parent,
                "Không có dữ liệu để xuất!",
                "Thông báo",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file");
        fileChooser.setSelectedFile(new File(defaultFileName + ".csv"));
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV Files (*.csv)", "csv"));

        int result = fileChooser.showSaveDialog(parent);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fileChooser.getSelectedFile();
        // Đảm bảo file có đuôi .csv
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getAbsolutePath() + ".csv");
        }

        // Kiểm tra file đã tồn tại
        if (file.exists()) {
            int confirm = JOptionPane.showConfirmDialog(parent,
                "File đã tồn tại. Bạn có muốn ghi đè?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try (PrintWriter writer = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream(file), "UTF-8"))) {
            // Ghi BOM cho UTF-8 (để Excel đọc đúng tiếng Việt)
            writer.print('\uFEFF');

            // Ghi header
            int columnCount = tableModel.getColumnCount();
            for (int i = 0; i < columnCount; i++) {
                writer.print(escapeCSV(tableModel.getColumnName(i)));
                if (i < columnCount - 1) {
                    writer.print(",");
                }
            }
            writer.println();

            // Ghi dữ liệu
            int rowCount = tableModel.getRowCount();
            for (int row = 0; row < rowCount; row++) {
                for (int col = 0; col < columnCount; col++) {
                    Object value = tableModel.getValueAt(row, col);
                    writer.print(escapeCSV(value != null ? value.toString() : ""));
                    if (col < columnCount - 1) {
                        writer.print(",");
                    }
                }
                writer.println();
            }

            JOptionPane.showMessageDialog(parent,
                "Xuất file thành công!\nĐường dẫn: " + file.getAbsolutePath(),
                "Thành công",
                JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(parent,
                "Lỗi khi xuất file: " + ex.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Escape giá trị CSV (bao bọc bằng dấu ngoặc kép nếu cần)
     */
    private static String escapeCSV(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
}
