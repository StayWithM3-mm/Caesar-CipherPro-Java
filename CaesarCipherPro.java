import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class CaesarCipherPro extends JFrame {

    // --- COLOR PALETTE ---
    private final Color BG_DARK = new Color(30, 32, 40);
    private final Color BG_MEDIUM = new Color(45, 47, 60);
    private final Color TEXT_PRIMARY = new Color(220, 220, 235);
    private final Color ACCENT_GOLD = new Color(255, 200, 80);
    private final Color BUTTON_COLOR = new Color(60, 63, 80);

    private JTextArea inputArea;
    private JTextField shiftField;
    private JTextArea outputArea;
    private JButton processButton;

    public CaesarCipherPro() {
        // 1. Setup Frame
        setTitle("Caesar Encryption Protocol v1.2");
        setSize(500, 700); // Made slightly taller for better spacing
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        // --- TOP BANNER ---
        CipherHeaderPanel headerPanel = new CipherHeaderPanel();
        headerPanel.setPreferredSize(new Dimension(500, 110));
        add(headerPanel, BorderLayout.NORTH);

        // --- MAIN CONTENT PANEL ---
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BG_DARK);
        // Added more padding on sides to make it look centered and neat
        mainPanel.setBorder(new EmptyBorder(20, 40, 20, 40));

        // >>> Input Section
        JLabel inputLabel = createStyledLabel("SECURE INPUT MESSAGE");
        inputArea = createStyledTextArea(5, 20, true);
        JScrollPane inputScroll = new JScrollPane(inputArea);
        styleScrollPane(inputScroll);
        
        mainPanel.add(inputLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(inputScroll);
        mainPanel.add(Box.createVerticalStrut(20));

        // >>> Shift Section
        JLabel shiftLabel = createStyledLabel("SHIFT KEY (Integer)");
        JLabel shiftHint = createStyledLabel("(Positive = Encrypt, Negative = Decrypt)");
        shiftHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        shiftHint.setForeground(new Color(150, 150, 170));

        shiftField = new JTextField();
        styleTextField(shiftField);
        // Force text field to not be too wide or too thin
        shiftField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        mainPanel.add(shiftLabel);
        mainPanel.add(shiftHint);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(shiftField);
        mainPanel.add(Box.createVerticalStrut(25));

        // >>> Button Section
        processButton = new JButton("RUN CIPHER OPERATION");
        styleButton(processButton);
        // Wrap button in a panel to handle sizing better
        JPanel buttonWrapper = new JPanel();
        buttonWrapper.setBackground(BG_DARK);
        buttonWrapper.add(processButton);
        // Fix: Align the wrapper itself to center
        buttonWrapper.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(buttonWrapper);
        mainPanel.add(Box.createVerticalStrut(25));

        // >>> Output Section
        JLabel outputLabel = createStyledLabel("ENCRYPTED / DECRYPTED RESULT");
        outputLabel.setForeground(ACCENT_GOLD);

        outputArea = createStyledTextArea(5, 20, false);
        outputArea.setBackground(new Color(35, 37, 45));
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14)); 
        JScrollPane outputScroll = new JScrollPane(outputArea);
        styleScrollPane(outputScroll);

        mainPanel.add(outputLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(outputScroll);

        add(mainPanel, BorderLayout.CENTER);

        // --- Event Listeners ---
        processButton.addActionListener(e -> performCipher());
        shiftField.addActionListener(e -> processButton.doClick());
    }


    // ================= HELPER METHODS (UPDATED FOR CENTER ALIGNMENT) =================
    
    private JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_PRIMARY);
        // FIX: Changed from LEFT_ALIGNMENT to CENTER_ALIGNMENT
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JTextArea createStyledTextArea(int rows, int cols, boolean editable) {
        JTextArea area = new JTextArea(rows, cols);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(editable);
        area.setBackground(BG_MEDIUM);
        area.setForeground(TEXT_PRIMARY);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BG_MEDIUM.darker(), 1), 
                new EmptyBorder(8, 8, 8, 8)));
        area.setCaretColor(ACCENT_GOLD);
        return area;
    }

    private void styleTextField(JTextField field) {
        field.setBackground(BG_MEDIUM);
        field.setForeground(ACCENT_GOLD);
        field.setFont(new Font("Segoe UI", Font.BOLD, 16));
        field.setCaretColor(ACCENT_GOLD);
        field.setHorizontalAlignment(JTextField.CENTER); // Center the typing text too
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BG_MEDIUM.darker(), 1), 
                new EmptyBorder(8, 8, 8, 8)));
        // FIX: Changed from LEFT_ALIGNMENT to CENTER_ALIGNMENT
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(BUTTON_COLOR);
        btn.setForeground(ACCENT_GOLD);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT_GOLD, 2),
                new EmptyBorder(10, 30, 10, 30)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(BUTTON_COLOR.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(BUTTON_COLOR);
            }
        });
    }

    private void styleScrollPane(JScrollPane scroll) {
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_MEDIUM);
        // FIX: Changed from LEFT_ALIGNMENT to CENTER_ALIGNMENT
        scroll.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // ================= CIPHER LOGIC =================
    private void performCipher() {
        try {
            String message = inputArea.getText();
            String shiftText = shiftField.getText();

            if(message.isEmpty()) {
                showError("Input stream is empty. Please provide data.");
                return;
            }
            if(shiftText.isEmpty()) {
                showError("Encryption key missing. Please enter a shift value.");
                return;
            }

            int shift = Integer.parseInt(shiftText.trim());
            StringBuilder result = new StringBuilder();

            for(int i=0; i < message.length(); i++) {
                char ch = message.charAt(i);
                if(Character.isLetter(ch)) {
                    char base = Character.isLowerCase(ch) ? 'a' : 'A';
                    int originalPosition = ch - base;
                    int newPosition = Math.floorMod(originalPosition + shift, 26);
                    char newChar = (char) (base + newPosition);
                    result.append(newChar);
                } else {
                    result.append(ch);
                }
            }
            outputArea.setText(result.toString());

        } catch (NumberFormatException ex) {
            showError("Invalid Key Format. Shift must be an integer.");
        }
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Protocol Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        try { 
             UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new CaesarCipherPro().setVisible(true));
    }

    // ================= HEADER PANEL =================
    class CipherHeaderPanel extends JPanel {
        private BufferedImage logoImage;

        public CipherHeaderPanel() {
            try {
                File imageFile = new File("cipher_logo.png");
                if (imageFile.exists()) {
                    logoImage = ImageIO.read(imageFile);
                }
            } catch (IOException e) {
                // Ignore error, just don't draw image
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            GradientPaint gp = new GradientPaint(0, 0, new Color(40, 45, 70), w, h, BG_DARK);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);

            // Background circles
            g2d.setColor(new Color(255, 255, 255, 15));
            g2d.setStroke(new BasicStroke(2));
            g2d.draw(new Ellipse2D.Double(-50, -50, h+100, h+100));
            g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{9}, 0));
            g2d.draw(new Ellipse2D.Double(w - 80, h/2 - 40, 160, 160));

            // Text Setup
            g2d.setFont(new Font("Segoe UI", Font.BOLD, 28));
            String title = "CAESAR CIPHER";
            
            g2d.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            String subTitle = "SECURE TRANSMISSION TOOL";
            FontMetrics fmSub = g2d.getFontMetrics();

            int textXPos;

            if (logoImage != null) {
                int targetSize = 80; 
                int imgY = (h - targetSize) / 2;
                g2d.drawImage(logoImage, 30, imgY, targetSize, targetSize, null);
                textXPos = 30 + targetSize + 20; 
            } else {
                FontMetrics fmTitle = g2d.getFontMetrics();
                textXPos = (w - fmTitle.stringWidth(title)) / 2;
            }
            
            g2d.setColor(ACCENT_GOLD);
            g2d.drawString(title, textXPos, h/2 + 5);

            g2d.setColor(TEXT_PRIMARY);
            int subX = (logoImage != null) ? textXPos : (w - fmSub.stringWidth(subTitle)) / 2;
            g2d.drawString(subTitle, subX, h/2 + 25);
        }
    }
}