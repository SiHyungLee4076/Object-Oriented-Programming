/*import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class OddEvenCheck extends JFrame {
    //필드
    //생성자
    public OddEvenCheck() {
        super("홀짝 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 230);
        setContentPane(new MyPanel());	//패널 부착
        setVisible(true);
    }

    //메소드

    //패널 클래스 정의
    class MyPanel extends JPanel {
        //필드
        private JLabel label = new JLabel("?");
        private JLabel message = new JLabel("무엇일까???");
        private Random num = new Random();
        private JButton btns[] = {
            new JButton("홀"),
            new JButton("짝"),
            new JButton("확인"),
            new JButton("다시")
        };
        private int answer;
        private String user = ""; // 사용자 선택 저장
        //생성자
        private MyPanel() {
            setLayout(null);
            label.setFont(new Font("고딕", Font.PLAIN, 30));
            label.setSize(70, 70);
            label.setBackground(Color.magenta);
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setOpaque(true);
            label.setLocation(130, 30);
            add(label);

            message.setSize(120, 30);
            message.setLocation(130, 120);
            add(message);

            for (int i = 0; i < btns.length; i++) {
                JButton b = btns[i];
                b.setSize(70, 30);
                b.setLocation(10 + i * 80, 160);
                //이벤트 부착
                b.addActionListener(new MyAction());
                add(b);
            }
            answer = num.nextInt(10) + 1;
            //메소드
        }

        //이벤트 리스너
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
                        check();	// 여기서 user 초기화하면 오류남...
                        break;
                    case "다시":
                        restart();
                        user = ""; // 게임 다시 시작 시 사용자 선택 초기화
                        break;
                }
            }

            void check() {
                if (user.isEmpty()) {
                    message.setText("홀이나 짝 먼저 선택!");
                    return;
                }

                label.setText(Integer.toString(answer));
                String check;
                if (answer % 2 == 1) // 정답이 홀 인 경우
                    check = "홀";
                else // 정답이 짝 인 경우
                    check = "짝";

                if (user.equals(check))
                    check += "! 맞았어요.";
                else
                    check += "! 아쉽군요";
                message.setText(check);
            }

            void restart() {
                Random num = new Random();
                answer = num.nextInt(10) + 1;
                label.setText("?");
                message.setText("무엇일까요?");
            }
        }
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        new OddEvenCheck();
    }
}*/