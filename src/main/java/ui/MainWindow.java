// ui/MainWindow.java - 修复后的主窗口
package ui;

import util.HashCalculator;
import util.FileUtils;
import model.HashResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
// 添加缺失的导入
import java.util.concurrent.ExecutionException;

public class MainWindow extends JFrame {
    private JTextField filePathField;
    private JButton selectFileButton;
    private JButton calculateButton;
    private JComboBox<String> hashAlgorithmCombo;
    private JTextArea resultArea;
    private JProgressBar progressBar;
    private JLabel statusLabel;
    private JLabel fileSizeLabel;
    private File selectedFile;

    // 支持的哈希算法
    private final String[] HASH_ALGORITHMS = {
            "MD5", "SHA-1", "SHA-256", "SHA-384", "SHA-512"
    };

    public MainWindow() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setWindowProperties();
    }

    private void initializeComponents() {
        // 文件选择组件
        filePathField = new JTextField();
        filePathField.setEditable(false);
        filePathField.setBackground(Color.WHITE);

        selectFileButton = UIComponents.createStyledButton("选择文件",
                new Color(52, 152, 219), Color.WHITE);

        // 哈希算法选择
        hashAlgorithmCombo = new JComboBox<>(HASH_ALGORITHMS);
        hashAlgorithmCombo.setSelectedIndex(2); // 默认选择SHA-256

        // 计算按钮
        calculateButton = UIComponents.createStyledButton("计算哈希值",
                new Color(46, 204, 113), Color.WHITE);
        calculateButton.setEnabled(false);

        // 结果显示区域
        resultArea = new JTextArea(10, 50);
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        resultArea.setBackground(new Color(248, 249, 250));
        resultArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 进度条和状态标签
        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setVisible(false);

        statusLabel = new JLabel("请选择一个文件");
        statusLabel.setForeground(new Color(108, 117, 125));

        fileSizeLabel = new JLabel("");
        fileSizeLabel.setForeground(new Color(108, 117, 125));
    }

    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));

        // 顶部面板 - 文件选择
        JPanel topPanel = createFileSelectionPanel();
        add(topPanel, BorderLayout.NORTH);

        // 中央面板 - 结果显示
        JPanel centerPanel = createResultPanel();
        add(centerPanel, BorderLayout.CENTER);

        // 底部面板 - 状态和进度
        JPanel bottomPanel = createStatusPanel();
        add(bottomPanel, BorderLayout.SOUTH);

        // 添加边距
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(15, 15, 15, 15));
    }

    private JPanel createFileSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("文件选择"));

        // 文件路径显示
        JPanel pathPanel = new JPanel(new BorderLayout(5, 5));
        pathPanel.add(new JLabel("文件路径:"), BorderLayout.WEST);
        pathPanel.add(filePathField, BorderLayout.CENTER);
        pathPanel.add(selectFileButton, BorderLayout.EAST);

        // 算法选择和计算按钮
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(new JLabel("哈希算法:"));
        controlPanel.add(hashAlgorithmCombo);
        controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(calculateButton);

        // 文件信息
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.add(fileSizeLabel);

        panel.add(pathPanel, BorderLayout.NORTH);
        panel.add(controlPanel, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("计算结果"));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        panel.add(scrollPane, BorderLayout.CENTER);

        // 添加复制按钮
        JButton copyButton = UIComponents.createStyledButton("复制结果",
                new Color(155, 89, 182), Color.WHITE);
        copyButton.addActionListener(e -> copyResultToClipboard());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(copyButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 5));

        panel.add(statusLabel, BorderLayout.WEST);
        panel.add(progressBar, BorderLayout.CENTER);

        return panel;
    }

    private void setupEventHandlers() {
        // 文件选择按钮事件
        selectFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectFile();
            }
        });

        // 计算按钮事件
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateHash();
            }
        });
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setDialogTitle("选择要计算哈希值的文件");

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());

            // 显示文件大小
            String fileSize = FileUtils.formatFileSize(selectedFile.length());
            fileSizeLabel.setText("文件大小: " + fileSize);

            calculateButton.setEnabled(true);
            statusLabel.setText("文件已选择，可以开始计算");
            resultArea.setText("");
        }
    }

    private void calculateHash() {
        if (selectedFile == null || !selectedFile.exists()) {
            JOptionPane.showMessageDialog(this, "请先选择一个有效的文件",
                    "错误", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String algorithm = (String) hashAlgorithmCombo.getSelectedItem();

        // 修复：使用SwingWorker替代方案或确保正确导入
        // 创建一个线程来执行哈希计算，避免界面冻结
        Thread calculationThread = new Thread(() -> {
            try {
                // 更新UI状态
                SwingUtilities.invokeLater(() -> {
                    progressBar.setVisible(true);
                    progressBar.setIndeterminate(true);
                    calculateButton.setEnabled(false);
                    statusLabel.setText("正在计算 " + algorithm + " 哈希值...");
                });

                // 计算哈希值
                HashResult result = HashCalculator.calculateHash(selectedFile, algorithm);

                // 在EDT中更新UI
                SwingUtilities.invokeLater(() -> {
                    displayResult(result);
                    progressBar.setVisible(false);
                    calculateButton.setEnabled(true);
                });

            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(MainWindow.this,
                            "计算哈希值时发生错误: " + e.getMessage(),
                            "错误", JOptionPane.ERROR_MESSAGE);
                    statusLabel.setText("计算失败");
                    progressBar.setVisible(false);
                    calculateButton.setEnabled(true);
                });
            }
        });

        calculationThread.setDaemon(true);
        calculationThread.start();
    }

    private void displayResult(HashResult result) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== 文件哈希计算结果 ==========\n\n");
        sb.append("文件路径: ").append(result.getFilePath()).append("\n");
        sb.append("文件大小: ").append(FileUtils.formatFileSize(result.getFileSize())).append("\n");
        sb.append("哈希算法: ").append(result.getAlgorithm()).append("\n");
        sb.append("计算时间: ").append(result.getCalculationTime()).append(" ms\n\n");
        sb.append("哈希值:\n");
        sb.append(result.getHashValue().toUpperCase()).append("\n\n");
        sb.append("哈希值 (小写):\n");
        sb.append(result.getHashValue().toLowerCase()).append("\n");
        sb.append("\n").append("=========================================\n");

        resultArea.setText(sb.toString());
        statusLabel.setText("计算完成");
    }

    private void copyResultToClipboard() {
        if (resultArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "没有可复制的内容",
                    "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Toolkit.getDefaultToolkit().getSystemClipboard()
                .setContents(new java.awt.datatransfer.StringSelection(resultArea.getText()), null);

        JOptionPane.showMessageDialog(this, "结果已复制到剪贴板",
                "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    private void setWindowProperties() {
        setTitle("文件哈希值计算器 v1.0");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(600, 400));
    }
}