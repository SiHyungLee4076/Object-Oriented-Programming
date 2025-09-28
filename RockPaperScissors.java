import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"가위", "바위", "보"};

        while (true) {
            System.out.println("가위, 바위, 보 중 하나를 선택하세요. 종료하려면 '종료'를 입력하세요.");
            String userChoice = scanner.nextLine();

            if (userChoice.equalsIgnoreCase("종료")) {
                System.out.println("게임을 종료합니다.");
                break;
            }

            boolean validChoice = false;
            for (String choice : choices) {
                if (userChoice.equals(choice)) {
                    validChoice = true;
                    break;
                }
            }

            if (!validChoice) {
                System.out.println("잘못된 입력입니다. 가위, 바위, 보 중 하나를 입력하세요.");
                continue;
            }

            int computerIndex = random.nextInt(3);
            String computerChoice = choices[computerIndex];

            System.out.println("컴퓨터의 선택: " + computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("비겼습니다!");
            } else if ((userChoice.equals("가위") && computerChoice.equals("보")) ||
                       (userChoice.equals("바위") && computerChoice.equals("가위")) ||
                       (userChoice.equals("보") && computerChoice.equals("바위"))) {
                System.out.println("이겼습니다!");
            } else {
                System.out.println("졌습니다!");
            }
        }

        scanner.close();
    }
}


