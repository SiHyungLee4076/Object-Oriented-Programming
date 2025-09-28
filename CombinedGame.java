/*import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CombinedGame extends JFrame {
    public CombinedGame() {
        setTitle("홀짝 및 다이스 베팅 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);

        JTabbedPane tabbedPane = new JTabbedPane();

        // 홀짝 게임 탭
        tabbedPane.addTab("홀짝 게임", new OddEvenPanel());

        // 다이스 베팅 게임 탭
        tabbedPane.addTab("다이스 베팅 게임", new DiceBettingPanel());

        add(tabbedPane);
        setVisible(true);
    }

    // 홀짝 게임 패널
    class OddEvenPanel extends JPanel {
        private JLabel label = new JLabel("?");
        private JLabel message = new JLabel("무엇일까???");
        private String user;
        
        private JButton btns[] = {
                new JButton("홀"),
                new JButton("짝"),
                new JButton("확인"),
                new JButton("다시")
        };

        public OddEvenPanel() {
            setLayout(null);
            label.setFont(new Font("고딕", Font.PLAIN, 30));
            label.setSize(70, 70);
            label.setBackground(Color.magenta);
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setOpaque(true);
            label.setLocation(100, 30);
            add(label);

            message.setSize(120, 30);
            message.setLocation(80, 120);
            add(message);

            for (int i = 0; i < btns.length; i++) {
                JButton b = btns[i];
                b.setSize(50, 30);
                b.setLocation(10 + i * 60, 160);
                b.addActionListener(new MyAction());
                add(b);
            }
        }

        class MyAction implements ActionListener {
            public void actionPerformed(ActionEvent e) {
                JButton b = (JButton) e.getSource();
                switch (b.getText()) {
                    case "홀":
                        user = "홀";
                        break;
                    case "짝":
                        user = "짝";
                        break;
                    case "확인":
                        check();
                        break;
                    case "다시":
                        restart();
                        break;
                }
            }
        }

        private void check() {
            int result = (int) (Math.random() * 10) + 1;
            label.setText(String.valueOf(result));
            if ((result % 2 == 0 && "짝".equals(user)) || (result % 2 != 0 && "홀".equals(user))) {
                message.setText("정답입니다!");
            } else {
                message.setText("틀렸습니다.");
            }
        }

        private void restart() {
            label.setText("?");
            message.setText("무엇일까???");
            user = "";
        }
    }

    // 다이스 베팅 게임 패널
    class DiceBettingPanel extends JPanel {
        private JLabel balanceLabel;
        private JLabel dice1Label, dice2Label;
        private JLabel bigBetLabel, smallBetLabel, doubleBetLabel;
        private int balance = 1000;
        private int bigBet = 0, smallBet = 0, doubleBet = 0;
        private JButton confirmButton;

        public DiceBettingPanel() {
            setLayout(new BorderLayout());

            JPanel topPanel = new JPanel();
            topPanel.setLayout(new FlowLayout());
            balanceLabel = new JLabel("잔고: " + balance + "골드");
            dice1Label = createDiceLabel(Color.MAGENTA);
            dice2Label = createDiceLabel(Color.GREEN);
            resetDiceDisplay();
            topPanel.add(balanceLabel);
            topPanel.add(dice1Label);
            topPanel.add(dice2Label);
            add(topPanel, BorderLayout.NORTH);

            JPanel betPanel = new JPanel();
            betPanel.setLayout(new GridLayout(3, 1));
            JPanel bigPanel = createBetPanel("BIG", 2, e -> updateBet("BIG", -5), e -> updateBet("BIG", 5));
            bigBetLabel = (JLabel) bigPanel.getComponent(1);
            betPanel.add(bigPanel);

            JPanel smallPanel = createBetPanel("SMALL", 2, e -> updateBet("SMALL", -5), e -> updateBet("SMALL", 5));
            smallBetLabel = (JLabel) smallPanel.getComponent(1);
            betPanel.add(smallPanel);

            JPanel doublePanel = createBetPanel("DOUBLE", 6, e -> updateBet("DOUBLE", -5), e -> updateBet("DOUBLE", 5));
            doubleBetLabel = (JLabel) doublePanel.getComponent(1);
            betPanel.add(doublePanel);

            add(betPanel, BorderLayout.CENTER);

            JPanel bottomPanel = new JPanel();
            bottomPanel.setLayout(new FlowLayout());
            confirmButton = new JButton("베팅 확인");
            JButton cancelButton = new JButton("베팅 취소");
            bottomPanel.add(confirmButton);
            bottomPanel.add(cancelButton);
            add(bottomPanel, BorderLayout.SOUTH);

            confirmButton.addActionListener(e -> confirmBet());
            cancelButton.addActionListener(e -> cancelBet());
        }

        private JLabel createDiceLabel(Color bgColor) {
            JLabel label = new JLabel("?", SwingConstants.CENTER);
            label.setFont(new Font("Serif", Font.BOLD, 24));
            label.setOpaque(true);
            label.setBackground(bgColor);
            label.setForeground(Color.BLACK);
            label.setPreferredSize(new Dimension(50, 50));
            return label;
        }

        private void resetDiceDisplay() {
            dice1Label.setText("?");
            dice2Label.setText("?");
        }

        private JPanel createBetPanel(String name, int multiplier, ActionListener minusAction, ActionListener plusAction) {
            JPanel panel = new JPanel();
            panel.setLayout(new FlowLayout());
            JLabel betNameLabel = new JLabel(name + " " + multiplier + "배");
            JLabel currentBetLabel = new JLabel("0골드");
            JButton minusButton = new JButton("-5");
            JButton plusButton = new JButton("+5");

            minusButton.addActionListener(minusAction);
            plusButton.addActionListener(plusAction);

            panel.add(betNameLabel);
            panel.add(currentBetLabel);
            panel.add(minusButton);
            panel.add(plusButton);

            return panel;
        }

        private void updateBet(String type, int amount) {
            if (type.equals("BIG")) {
                bigBet = Math.max(0, bigBet + amount);
                bigBetLabel.setText(bigBet + "골드");
            } else if (type.equals("SMALL")) {
                smallBet = Math.max(0, smallBet + amount);
                smallBetLabel.setText(smallBet + "골드");
            } else if (type.equals("DOUBLE")) {
                doubleBet = Math.max(0, doubleBet + amount);
                doubleBetLabel.setText(doubleBet + "골드");
            }
        }

        private void confirmBet() {
            int totalBet = bigBet + smallBet + doubleBet;
            if (totalBet > balance) {
                JOptionPane.showMessageDialog(this, "잔고가 부족합니다.");
            } else {
                balance -= totalBet;
                balanceLabel.setText("잔고: " + balance + "골드");
                rollDice();

                int dice1 = Integer.parseInt(dice1Label.getText());
                int dice2 = Integer.parseInt(dice2Label.getText());
                int sum = dice1 + dice2;

                if (sum == 7) {
                    JOptionPane.showMessageDialog(this, "7이 나왔습니다! 잔고가 유지됩니다");
                    balance += totalBet;
                }

                if (bigBet > 0 && sum >= 8) {
                    balance += bigBet * 2;
                    JOptionPane.showMessageDialog(this, "BIG 베팅 승리! 잔고에 " + (bigBet * 2) + "골드 추가");
                }

                if (smallBet > 0 && sum <= 6) {
                    balance += smallBet * 2;
                    JOptionPane.showMessageDialog(this, "SMALL 베팅 승리! 잔고에 " + (smallBet * 2) + "골드 추가");
                }

                if (doubleBet > 0 && dice1 == dice2) {
                    balance += doubleBet * 6;
                    JOptionPane.showMessageDialog(this, "DOUBLE 베팅 승리! 잔고에 " + (doubleBet * 6) + "골드 추가");
                }

                balanceLabel.setText("잔고: " + balance + "골드");
                switchToRetryButton();
            }
        }

        private void rollDice() {
            int dice1 = (int) (Math.random() * 6) + 1;
            int dice2 = (int) (Math.random() * 6) + 1;
            dice1Label.setText(String.valueOf(dice1));
            dice2Label.setText(String.valueOf(dice2));
        }

        private void switchToRetryButton() {
            confirmButton.setEnabled(false);
            resetDiceDisplay();
        }

        private void cancelBet() {
            bigBet = smallBet = doubleBet = 0;
            bigBetLabel.setText("0골드");
            smallBetLabel.setText("0골드");
            doubleBetLabel.setText("0골드");
        }
    }

    public static void main(String[] args) {
        new CombinedGame();
    }
}*/