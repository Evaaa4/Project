import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LexiGuess extends JFrame {

    // ------Colors------//
    private static final Color BG_DARK = new Color(8, 10, 18);
    private static final Color GOLD = new Color(212, 175, 95);
    private static final Color GOLD_DIM = new Color(140, 110, 50);
    private static final Color SILVER = new Color(180, 185, 200);
    private static final Color TEXT_WHITE = new Color(235, 232, 225);
    private static final Color TEXT_MUTED = new Color(120, 118, 130);
    private static final Color EASY_CLR = new Color(70, 170, 100);
    private static final Color MEDIUM_CLR = new Color(190, 155, 40);
    private static final Color HARD_CLR = new Color(180, 70, 70);

    private JLabel sessionScoreLabel;

    public LexiGuess() {
        setTitle("LexiGuess — Vocabulary Enhancement Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(BG_DARK);

        add(buildMenuScreen());

        setSize(960, 780);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ------Menu Screen------//
    private JPanel buildMenuScreen() {
        JPanel root = new GradientPanel(BG_DARK, new Color(12, 15, 28));
        root.setLayout(new BorderLayout());

        // Top nav bar
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 12));
        topBar.setOpaque(false);
        JButton instrBtn = makeLinkButton("How to Play");
        JButton exitBtn = makeLinkButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));
        topBar.add(instrBtn);
        topBar.add(exitBtn);
        root.add(topBar, BorderLayout.NORTH);

        // Center
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(10, 80, 20, 80));

        center.add(makeOrnamentLabel("— ✦ —"));
        center.add(Box.createVerticalStrut(10));

        JLabel title = new JLabel("LexiGuess", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 58));
        title.setForeground(GOLD);
        title.setAlignmentX(CENTER_ALIGNMENT);
        center.add(title);

        JLabel sub = new JLabel("— Vocabulary Enhancement Game —", SwingConstants.CENTER);
        sub.setFont(new Font("Serif", Font.ITALIC, 15));
        sub.setForeground(GOLD_DIM);
        sub.setAlignmentX(CENTER_ALIGNMENT);
        center.add(sub);

        center.add(Box.createVerticalStrut(8));
        center.add(makeOrnamentLabel("◆  ◇  ◆"));
        center.add(Box.createVerticalStrut(28));

        JLabel chooseLbl = new JLabel("Choose Your Challenge", SwingConstants.CENTER);
        chooseLbl.setFont(new Font("Serif", Font.BOLD, 22));
        chooseLbl.setForeground(TEXT_WHITE);
        chooseLbl.setAlignmentX(CENTER_ALIGNMENT);
        center.add(chooseLbl);
        center.add(Box.createVerticalStrut(20));

        // Difficulty cards
        JPanel diffRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 22, 0));
        diffRow.setOpaque(false);
        diffRow.add(makeDiffCard("EASY", "Novice", "4-letter words", "6 attempts", EASY_CLR, "✦"));
        diffRow.add(makeDiffCard("MEDIUM", "Scholar", "5-letter words", "6 attempts", MEDIUM_CLR, "✦✦"));
        diffRow.add(makeDiffCard("HARD", "Mastermind", "6+ letter words", "6 attempts", HARD_CLR, "✦✦✦"));
        center.add(diffRow);

        center.add(Box.createVerticalStrut(30));
        sessionScoreLabel = new JLabel("Session Score: 0", SwingConstants.CENTER);
        sessionScoreLabel.setFont(new Font("Serif", Font.BOLD, 16));
        sessionScoreLabel.setForeground(GOLD);
        sessionScoreLabel.setAlignmentX(CENTER_ALIGNMENT);
        center.add(sessionScoreLabel);

        root.add(center, BorderLayout.CENTER);

        JLabel bottomOrnament = new JLabel("◆  ◇  ◆", SwingConstants.CENTER);
        bottomOrnament.setFont(new Font("Serif", Font.PLAIN, 14));
        bottomOrnament.setForeground(GOLD_DIM);
        bottomOrnament.setBorder(BorderFactory.createEmptyBorder(0, 0, 16, 0));
        root.add(bottomOrnament, BorderLayout.SOUTH);

        return root;
    }

    private JPanel makeDiffCard(String diff, String rankTitle, String wordInfo,
            String attempts, Color accent, String stars) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint bg = new GradientPaint(0, 0,
                        new Color(accent.getRed() / 7, accent.getGreen() / 7, accent.getBlue() / 7),
                        0, getHeight(),
                        new Color(accent.getRed() / 11, accent.getGreen() / 11, accent.getBlue() / 11));
                g2.setPaint(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(accent);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 15, 15);
                g2.setColor(new Color(255, 255, 255, 12));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(4, 4, getWidth() - 9, getHeight() - 9, 12, 12);
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(208, 210));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(18, 16, 18, 16));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel starsLbl = new JLabel(stars, SwingConstants.CENTER);
        starsLbl.setFont(new Font("Serif", Font.PLAIN, 13));
        starsLbl.setForeground(accent);
        starsLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel titleLbl = new JLabel(diff, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Serif", Font.BOLD, 24));
        titleLbl.setForeground(accent);
        titleLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel rankLbl = new JLabel(rankTitle, SwingConstants.CENTER);
        rankLbl.setFont(new Font("Serif", Font.ITALIC, 13));
        rankLbl.setForeground(SILVER);
        rankLbl.setAlignmentX(CENTER_ALIGNMENT);

        JPanel sepLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 80));
                g.drawLine(10, 0, getWidth() - 10, 0);
            }
        };
        sepLine.setOpaque(false);
        sepLine.setPreferredSize(new Dimension(160, 4));
        sepLine.setMaximumSize(new Dimension(160, 4));
        sepLine.setAlignmentX(CENTER_ALIGNMENT);

        JLabel wordLbl = new JLabel(wordInfo, SwingConstants.CENTER);
        wordLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        wordLbl.setForeground(TEXT_MUTED);
        wordLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel attLbl = new JLabel(attempts, SwingConstants.CENTER);
        attLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        attLbl.setForeground(TEXT_MUTED);
        attLbl.setAlignmentX(CENTER_ALIGNMENT);

        JButton playBtn = new JButton("Play  →") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
            }
        };
        playBtn.setFont(new Font("Serif", Font.BOLD, 13));
        playBtn.setForeground(BG_DARK);
        playBtn.setContentAreaFilled(false);
        playBtn.setBorderPainted(false);
        playBtn.setFocusPainted(false);
        playBtn.setOpaque(false);
        playBtn.setMaximumSize(new Dimension(140, 32));
        playBtn.setAlignmentX(CENTER_ALIGNMENT);
        playBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        playBtn.addActionListener(e -> {
        });

        card.add(starsLbl);
        card.add(Box.createVerticalStrut(4));
        card.add(titleLbl);
        card.add(rankLbl);
        card.add(Box.createVerticalStrut(8));
        card.add(sepLine);
        card.add(Box.createVerticalStrut(8));
        card.add(wordLbl);
        card.add(attLbl);
        card.add(Box.createVerticalGlue());
        card.add(playBtn);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(accent, 2),
                        BorderFactory.createEmptyBorder(17, 15, 17, 15)));
                card.repaint();
            }

            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(18, 16, 18, 16));
                card.repaint();
            }
        });
        return card;
    }

    // ------Helpers------//
    private JButton makeLinkButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Serif", Font.ITALIC, 13));
        btn.setForeground(GOLD_DIM);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(GOLD);
            }

            public void mouseExited(MouseEvent e) {
                btn.setForeground(GOLD_DIM);
            }
        });
        return btn;
    }

    private JLabel makeOrnamentLabel(String text) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("Serif", Font.PLAIN, 16));
        lbl.setForeground(GOLD_DIM);
        lbl.setAlignmentX(CENTER_ALIGNMENT);
        return lbl;
    }

    static class GradientPanel extends JPanel {
        private final Color c1, c2;

        GradientPanel(Color c1, Color c2) {
            this.c1 = c1;
            this.c2 = c2;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setPaint(new GradientPaint(0, 0, c1, 0, getHeight(), c2));
            g2.fillRect(0, 0, getWidth(), getHeight());
            super.paintComponent(g);
        }
    }

    // ------Main------//
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(LexiGuess::new);
    }
}