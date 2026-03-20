// FileHashCalculator.java - 简化版本（100%兼容）
import ui.MainWindow;
import javax.swing.SwingUtilities;

public class FileHashCalculator {
    public static void main(String[] args) {
        // 直接启动GUI，不设置外观（避免兼容性问题）
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainWindow().setVisible(true);
            }
        });
    }
}