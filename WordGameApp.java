/*import java.util.Scanner;

public class WordGameApp {//클래스 = 필스 + 생성자 + 메소드
    private Scanner sc;
    private String startWord = "아버지";
    private Player[] players;

    WordGameApp(){
        sc = new Scanner(System.in);
    }

    private void createPlayers() {
        System.out.print("게임에 참가하는 인원? >>");
        int n = sc.nextInt();
        players = new Player[n];

        //참가지의 이름 입력 for
        for(int i = 0; i < n; i++) {
            System.out.print("참가자의 이름을 입력하세요>>");
            String name = sc.next();
            players[i] = new Player(name);
        }
    }

    void run() {
        System.out.println("끝말잇기 게임을 시작합니다......");
        createPlayers();
        String lastWord = startWord;
        System.out.println("시작 단어는 " + lastWord + "입니다.");

        int next = 0;
        while(true) {
            //if
            Player currentPlayer = players[next];
            String newWord = currentPlayer.getWordFromUSer();
            if (!currentPlayer.checkSuccess(lastWord)) {
                System.out.println(currentPlayer.getName() + "이(가) 졌습니다!");
                break;
            }
            //0,1,2를 반복하도록 % 연산자를 활용
            lastWord = newWord;  // 성공하면 단어 교체
            next ++;
            next = (next) % players.length;  // 플레이어 순환
        }
    }

    public static void main(String[] args) {
        WordGameApp wordgame = new WordGameApp();
        wordgame.run();
    }
}

class Player { //클래스=필드+생성자+메소드
    // 필드
    private Scanner sc;
    private String name;	// 필드 name
    private String word;

    //생성자 메소드
    Player(String name) {	// 매개변수 name
        this.name = name;
        sc = new Scanner(System.in);
    }
    //get 기능 메소드
    public String getName() {
        return name;
    }

    public String getWordFromUSer() {
        System.out.print(name + ">>");
        word = sc.next();
        return word;
    }

    public boolean checkSuccess(String lastWord) {
        int lastIndex = lastWord.length()-1;

        if(lastWord.charAt(lastIndex) == word.charAt(0))
            return true;
        else
            return false;
    }
}*/