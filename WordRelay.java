import javax.swing.*;
import java.awt.*;

public class WordRelay extends JFrame {  // JFrame으로 확장

    public WordRelay() {
        setTitle("끝말잇기 게임");  // 창 제목을 설정
        setSize(400, 200);  // 창 크기를 설정
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JPanel을 추가하고, 텍스트를 직접 그립니다.
        MyPanel panel = new MyPanel();
        getContentPane().add(panel);

        setVisible(true);  // 화면에 창을 표시
    }

    // JPanel에 그리기
    class MyPanel extends JPanel {
        protected void paintComponent(Graphics g) {  // 그래픽스를 그리는 메서드
            super.paintComponent(g);  // 부모 클래스의 paintComponent 호출하여 기본적인 그리기 수행

            // 텍스트 그리기
            g.drawString("끝말잇기 게임을 시작합니다...", 50, 50);  // 시작 메시지
            g.drawString("게임에 참가하는 인원은 몇명입니까?", 50, 70);  // 참가 인원에 대한 질문
            g.drawString("시작하는 단어는 '아버지'입니다.", 50, 90);  // 시작 단어 안내
        }
    }

    public static void main(String[] args) {  // main함수
        new WordRelay();  // WordRelay 객체를 생성
    }
}
