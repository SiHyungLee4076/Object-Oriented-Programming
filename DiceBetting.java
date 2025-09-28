import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class DiceBetting extends JFrame {
    private JLabel balanceLabel;
    private JLabel dice1Label, dice2Label;
    private JLabel bigBetLabel, smallBetLabel, doubleBetLabel;
    private JLabel oddEvenBetLabel;  // 홀짝 배팅 라벨
    private int balance = 1000; // 초기 잔고
    private int bigBet = 0, smallBet = 0, doubleBet = 0, oddEvenBet = 0; // 홀짝 배팅 추가
    private String oddEvenChoice = ""; // 홀짝 선택 저장 변수 추가
    private JButton confirmButton; // 베팅 확인/다시하기 버튼
    private Timer gameTimer; // 게임 타이머
    private Random random = new Random(); // Random 객체 생성

    public DiceBetting() {
        setTitle("다이스 베팅 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);  // 화면 크기 늘리기
        setLayout(new BorderLayout());

        // 상단에 잔고와 주사위 표시
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        balanceLabel = new JLabel("잔고: " + balance + "골드");
        dice1Label = new JLabel("?", SwingConstants.CENTER);
        dice2Label = new JLabel("?", SwingConstants.CENTER);
        dice1Label.setFont(new Font("Serif", Font.BOLD, 24));
        dice2Label.setFont(new Font("Serif", Font.BOLD, 24));
        dice1Label.setOpaque(true);
        dice2Label.setOpaque(true);
        dice1Label.setBackground(Color.MAGENTA);
        dice2Label.setBackground(Color.GREEN);
        dice1Label.setForeground(Color.BLACK);
        dice2Label.setForeground(Color.BLACK);
        dice1Label.setPreferredSize(new Dimension(50, 50));
        dice2Label.setPreferredSize(new Dimension(50, 50));
        topPanel.add(balanceLabel);
        topPanel.add(dice1Label);
        topPanel.add(dice2Label);
        add(topPanel, BorderLayout.NORTH);

        // 중앙에 베팅 옵션
        JPanel betPanel = new JPanel();
        betPanel.setLayout(new GridLayout(4, 1));

        // BIG 베팅
        JPanel bigPanel = new JPanel();
        bigPanel.setLayout(new FlowLayout());
        JLabel bigLabel = new JLabel("BIG 2배");
        bigBetLabel = new JLabel("0골드");
        JButton bigMinusButton = new JButton("-5");
        JButton bigPlusButton = new JButton("+5");
        bigMinusButton.addActionListener(e -> updateBet("BIG", -5));
        bigPlusButton.addActionListener(e -> updateBet("BIG", 5));
        bigPanel.add(bigLabel);
        bigPanel.add(bigBetLabel);
        bigPanel.add(bigMinusButton);
        bigPanel.add(bigPlusButton);
        betPanel.add(bigPanel);

        // SMALL 베팅
        JPanel smallPanel = new JPanel();
        smallPanel.setLayout(new FlowLayout());
        JLabel smallLabel = new JLabel("SMALL 2배");
        smallBetLabel = new JLabel("0골드");
        JButton smallMinusButton = new JButton("-5");
        JButton smallPlusButton = new JButton("+5");
        smallMinusButton.addActionListener(e -> updateBet("SMALL", -5));
        smallPlusButton.addActionListener(e -> updateBet("SMALL", 5));
        smallPanel.add(smallLabel);
        smallPanel.add(smallBetLabel);
        smallPanel.add(smallMinusButton);
        smallPanel.add(smallPlusButton);
        betPanel.add(smallPanel);

        // DOUBLE 베팅
        JPanel doublePanel = new JPanel();
        doublePanel.setLayout(new FlowLayout());
        JLabel doubleLabel = new JLabel("DOUBLE 6배");
        doubleBetLabel = new JLabel("0골드");
        JButton doubleMinusButton = new JButton("-5");
        JButton doublePlusButton = new JButton("+5");
        doubleMinusButton.addActionListener(e -> updateBet("DOUBLE", -5));
        doublePlusButton.addActionListener(e -> updateBet("DOUBLE", 5));
        doublePanel.add(doubleLabel);
        doublePanel.add(doubleBetLabel);
        doublePanel.add(doubleMinusButton);
        doublePanel.add(doublePlusButton);
        betPanel.add(doublePanel);

        // 홀짝 베팅
        JPanel oddEvenPanel = new JPanel();
        oddEvenPanel.setLayout(new FlowLayout());
        JLabel oddEvenLabel = new JLabel("홀짝 50골드");
        oddEvenBetLabel = new JLabel("0골드");
        JButton oddEvenOddButton = new JButton("홀");
        JButton oddEvenEvenButton = new JButton("짝");
        oddEvenOddButton.addActionListener(e -> updateOddEvenBet("홀"));
        oddEvenEvenButton.addActionListener(e -> updateOddEvenBet("짝"));
        oddEvenPanel.add(oddEvenLabel);
        oddEvenPanel.add(oddEvenBetLabel);
        oddEvenPanel.add(oddEvenOddButton);
        oddEvenPanel.add(oddEvenEvenButton);
        betPanel.add(oddEvenPanel);

        add(betPanel, BorderLayout.CENTER);

        // 하단에 베팅 확인/취소 버튼
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout());
        confirmButton = new JButton("베팅 확인");
        JButton cancelButton = new JButton("베팅 취소");
        bottomPanel.add(confirmButton);
        bottomPanel.add(cancelButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // 베팅 확인과 취소 기능
        confirmButton.addActionListener(e -> confirmBet());
        cancelButton.addActionListener(e -> cancelBet());

        // 타이머 설정: 30초 후에 게임 종료
        gameTimer = new Timer(30000, e -> {
            System.out.println("30초 동안 어떠한 동작도 없어 종료됩니다");
            System.exit(0); // 창 닫기
        });

        // 게임 시작 시 타이머 시작
        gameTimer.start();

        setVisible(true);
    }

    // 베팅 업데이트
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
        resetTimer(); // 버튼 클릭 시 타이머 리셋
    }

    // 홀짝 배팅 업데이트
    private void updateOddEvenBet(String choice) {
        if (balance < 50) {
            JOptionPane.showMessageDialog(this, "잔고가 부족합니다.");
            return;
        }
        oddEvenChoice = choice; // 선택한 홀/짝 저장
        oddEvenBet = 50;  // 홀짝 배팅은 항상 50골드로 설정
        oddEvenBetLabel.setText(oddEvenBet + "골드 (" + choice + ")");
        resetTimer(); // 버튼 클릭 시 타이머 리셋
    }

    // 베팅 확인 메소드
    private void confirmBet() {
        int totalBet = bigBet + smallBet + doubleBet + oddEvenBet;
        if (totalBet > balance) {
            JOptionPane.showMessageDialog(this, "잔고가 부족합니다.");
        } else {
            balance -= totalBet;
            balanceLabel.setText("잔고: " + balance + "골드");
            rollDice(); // 주사위 결과 표시

            int dice1 = Integer.parseInt(dice1Label.getText());
            int dice2 = Integer.parseInt(dice2Label.getText());
            int sum = dice1 + dice2;

            // 홀짝 배팅 결과 확인
            if (oddEvenBet > 0) {
                String result = (sum % 2 == 0) ? "짝" : "홀";
                if (result.equals(oddEvenChoice)) { // 선택한 값과 비교
                    balance += oddEvenBet * 2;
                    JOptionPane.showMessageDialog(this, result + " 배팅 승리! 잔고에 " + (oddEvenBet * 2) + "골드 추가");
                } else {
                    JOptionPane.showMessageDialog(this, result + " 배팅 패배");
                }
            }

            // 주사위 결과에 따른 베팅 승리 확인
            if (bigBet > 0 && sum >= 8) {
                balance += bigBet * 2;
                JOptionPane.showMessageDialog(this, "BIG 배팅 승리! 잔고에 " + (bigBet * 2) + "골드 추가");
            }
            if (smallBet > 0 && sum <= 6) {
                balance += smallBet * 2;
                JOptionPane.showMessageDialog(this, "SMALL 배팅 승리! 잔고에 " + (smallBet * 2) + "골드 추가");
            }
            if (doubleBet > 0 && dice1 == dice2) {
                balance += doubleBet * 6;
                JOptionPane.showMessageDialog(this, "DOUBLE 배팅 승리! 잔고에 " + (doubleBet * 6) + "골드 추가");
            }

            // 잔고 표시 업데이트
            balanceLabel.setText("잔고: " + balance + "골드");
            cancelBet(); // 베팅 초기화
            resetTimer(); // 타이머 리셋
        }
    }

    // 베팅 초기화
    private void cancelBet() {
        bigBet = 0;
        smallBet = 0;
        doubleBet = 0;
        oddEvenBet = 0;
        oddEvenChoice = ""; // 홀짝 선택 초기화
        bigBetLabel.setText("0골드");
        smallBetLabel.setText("0골드");
        doubleBetLabel.setText("0골드");
        oddEvenBetLabel.setText("0골드");
        resetTimer(); // 버튼 클릭 시 타이머 리셋
    }

    // 주사위 굴리기
    private void rollDice() {
        int dice1 = random.nextInt(6) + 1;
        int dice2 = random.nextInt(6) + 1;
        dice1Label.setText(String.valueOf(dice1));
        dice2Label.setText(String.valueOf(dice2));
    }

    // 타이머 리셋
    private void resetTimer() {
        gameTimer.restart();
    }

    public static void main(String[] args) {
        new DiceBetting();
    }
}