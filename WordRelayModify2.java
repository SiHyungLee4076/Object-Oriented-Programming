import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WordRelayModify2 extends JFrame {
    private JTextArea textArea;  // 출력 영역
    private JTextField inputField;  // 입력 필드
    private Player[] players;  // 플레이어 배열
    private String startWord = "아버지";  // 시작 단어
    private String lastWord;  // 마지막 단어
    private String message = "게임에 참가하는 인원은 몇명입니까?";
    private int currentPlayerIndex = 0;  // 현재 턴인 플레이어 인덱스
    private int totalPlayers = 0;  // 총 플레이어 수
    private boolean isNameInputPhase = true;  // 이름 입력 단계 여부 확인
    private boolean isGameStarted = false;  // 게임 시작 여부 확인

    // 생성자: JFrame 및 구성 요소 초기화
    public WordRelayModify2() {
        setTitle("끝말잇기 게임");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        textArea = new JTextArea(10, 30);  // 출력 영역 생성
        textArea.setEditable(false);  // 출력 영역은 편집 불가능
        JScrollPane scrollPane = new JScrollPane(textArea);  // 스크롤 가능하도록 설정
        
        inputField = new JTextField(10);  // 입력 필드 생성
        inputField.addActionListener(new InputListener());  // 입력 리스너 추가
        
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(inputField, BorderLayout.SOUTH);
        
        getContentPane().add(panel);
        setVisible(true);
        
        printToConsole("자바 끝말잇기 게임을 시작합니다...\n");
        printToConsole(message + "\n");
    }

    // 콘솔에 출력하는 함수
    private void printToConsole(String output) {
        textArea.append(output);  // 출력 영역에 메시지 추가
        textArea.setCaretPosition(textArea.getDocument().getLength());  // 스크롤이 자동으로 밑으로 가도록 설정
    }

    // 승리자 발표 메서드
    private void declareWinner() {
        Player winner = players[0];
        for (Player player : players) {
            if (player.getLossCount() < winner.getLossCount()) {
                winner = player; // 최소 패배 수를 가진 플레이어 찾기
            }
        }
        printToConsole(winner.getName() + "이(가) 승리하였습니다!"); // 승자 메시지
    }

    // 입력 필드의 이벤트 리스너
    class InputListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String input = inputField.getText();  // 입력된 텍스트 가져오기
            inputField.setText("");  // 입력 필드 초기화
            
            if (totalPlayers == 0) {  // 참가 인원 질문에 대한 응답
                try {
                    totalPlayers = Integer.parseInt(input);  // 총 플레이어 수 입력
                    players = new Player[totalPlayers];  // 플레이어 배열 초기화
                    printToConsole("참가 인원: " + input + "명\n");
                    printToConsole("참가자의 이름을 입력하세요\n");
                } catch (NumberFormatException ex) {
                    printToConsole("숫자로 입력해 주세요.\n");  // 숫자가 아닌 경우 오류 메시지
                }
            } else if (isNameInputPhase) {  // 참가자 이름 입력
                players[currentPlayerIndex] = new Player(input);  // Player 객체 생성
                printToConsole(">> " + input + "\n");
                currentPlayerIndex++;
                if (currentPlayerIndex < totalPlayers) {
                    printToConsole("참가자의 이름을 입력하세요\n");
                } else {
                    printToConsole("시작하는 단어는 '" + startWord + "'입니다.\n");
                    lastWord = startWord;  // 마지막 단어 초기화
                    isNameInputPhase = false;  // 이름 입력 단계 종료
                    currentPlayerIndex = 0;  // 첫 번째 플레이어부터 시작
                    isGameStarted = true;  // 게임 시작
                    printToConsole(players[currentPlayerIndex].getName() + " >> ");
                }
            } else if (isGameStarted) {  // 게임 중
                Player currentPlayer = players[currentPlayerIndex];
                if (currentPlayer.checkSuccess(lastWord, input)) {
                    lastWord = input;  // 성공하면 마지막 단어 업데이트
                    printToConsole(input + "\n");
                    currentPlayerIndex = (currentPlayerIndex + 1) % totalPlayers;  // 다음 플레이어로 전환
                    printToConsole(players[currentPlayerIndex].getName() + " >> ");
                } else {
                    printToConsole(input + "\n");
                    currentPlayer.incrementLoss(); // 패배 수 증가
                    printToConsole(currentPlayer.getName() + "이 졌습니다! 패배 수: " + currentPlayer.getLossCount() + "\n");

                    if (currentPlayer.getLossCount() >= 3) { // 3번 패배 시 게임 종료
                        printToConsole(currentPlayer.getName() + "이(가) 3번 패배하여 게임 종료!\n");
                        declareWinner(); // 승자 발표
                        isGameStarted = false;  // 게임 종료
                    } else {
                        currentPlayerIndex = (currentPlayerIndex + 1) % totalPlayers;  // 다음 플레이어로 전환
                        printToConsole(players[currentPlayerIndex].getName() + " >> ");
                    }
                }
            }
        }
    }

    // 프로그램 실행
    public static void main(String[] args) {
        new WordRelayModify2();  // 게임 시작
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

    // 이름만 받는 생성자
    public Player(String name) {
        this(name, 0); // 기본적으로 나이를 0으로 설정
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
