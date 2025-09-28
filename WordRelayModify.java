/*import java.awt.Graphics;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class WordRelayModify extends JFrame {
    private Scanner sc;
    private String startWord = "아버지";
    private Player[] players;
    private MyPanel panel = new MyPanel();
    private String message = "";

    public WordRelayModify() {
        sc = new Scanner(System.in);
        setTitle("JPanel의 끝말잇기 게임");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(panel);
        setSize(400, 400);
        setVisible(true);
    }

    private void createPlayers() {
        System.out.print("게임에 참가하는 인원? >>");
        int n = sc.nextInt();
        players = new Player[n];

        for (int i = 0; i < n; i++) {
            System.out.print("참가자의 이름을 입력하세요>>");
            String name = sc.next();
            players[i] = new Player(name);
        }
    }

    void run() {
        System.out.println("끝말잇기 게임을 시작합니다......");
        createPlayers();
        String lastWord = startWord;
        setMessage("시작 단어는 " + lastWord + "입니다."); // 초기 메시지 설정

        int next = 0;
        while (true) {
            Player currentPlayer = players[next];
            String newWord = currentPlayer.getWordFromUser();
            if (!currentPlayer.checkSuccess(lastWord)) {
                setMessage(currentPlayer.getName() + "이(가) 졌습니다!"); // 패널에 결과 메시지 설정
                break;
            }
            lastWord = newWord; // 성공하면 단어 교체
            setMessage(lastWord + " ~ 다음에 " + currentPlayer.getName() + " >> " + newWord); // 패널에 메시지 설정
            next++;
            next = (next) % players.length; // 플레이어 순환
        }
        panel.repaint(); // 게임 종료 후 패널 갱신
    }

    private void setMessage(String message) { // 메시지 설정 메서드
        this.message = message;
        panel.repaint(); // 메시지 변경 후 패널 갱신
    }

    class MyPanel extends JPanel {
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawString("현재 단어: " + startWord, 20, 20); // 현재 단어 출력
            g.drawString("메시지: " + message, 20, 40); // 메시지 출력
            g.drawString("현재 참가자:", 20, 60); // 참가자 목록 출력
            int yPos = 80;
            if (players != null) {
                for (Player player : players) {
                    g.drawString(player.getName(), 20, yPos); // 각 참가자 이름 출력
                    yPos += 20; // 다음 줄로 이동
                }
            }
        }
    }

    public static void main(String[] args) {
        new WordRelay(); // 게임 시작
    }
}

class Player {
    private String name;  // 플레이어 이름
    private int lossCount = 0; // 패배 수
    private int age; // 플레이어 나이

    // 생성자: 플레이어 이름과 나이 초기화
    public Player(String name, int age) {
        this.name = name;  // 플레이어 이름 초기화
        this.age = age; // 플레이어 나이 초기화
    }

    // 플레이어 이름 반환
    public String getName() {
        return name;  // 플레이어 이름 반환
    }

    public void incrementLoss() {
        lossCount++; // 패배 수 증가
    }

    public int getLossCount() {
        return lossCount; // 패배 수 반환
    }

    public int getAge() {
        return age; // 플레이어 나이 반환
    }

    // 끝말잇기 성공 여부 체크 메서드
    public boolean checkSuccess(String lastWord, String newWord) {
        int lastIndex = lastWord.length() - 1;
        return lastWord.charAt(lastIndex) == newWord.charAt(0);  // 마지막 문자와 새 단어의 첫 문자 비교
    }
}
*/