import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;

class Word { 
	private String english; 
	private String korean; 
	public Word(String english, String korean) {
		this.english = english;
		this.korean = korean;
	}
	public String getEnglish() { return english; }
	public String getKorean() { return korean; }
	
}
public class WordQuiz {
	private String name; 
	private Vector<Word> v;

	public WordQuiz(String name) {
		this.name = name;
		v = new Vector<Word>();
		v.add(new Word("love", "사랑"));
		v.add(new Word("animal", "동물"));
		v.add(new Word("emotion", "감정"));
		v.add(new Word("human", "인간"));
		v.add(new Word("stock", "주식"));
		v.add(new Word("trade", "거래"));
		v.add(new Word("society", "사회"));
		v.add(new Word("baby", "아기"));
		v.add(new Word("honey", "꿀"));
		v.add(new Word("dall", "인형"));
	}
	
	private int makeExample(int ex[], int answerIndex) {
		int n[] = {-1, -1, -1, -1}; // -1로 초기화
		int index;
		for(int i=0; i<n.length; i++) {
			do {
				index = (int)(Math.random()*v.size());
			} while(index == answerIndex || exists(n, index)); 
			n[i] = index;
		}

		for(int i=0; i<n.length; i++) ex[i] = n[i];
		return (int)(Math.random()*n.length);
	}
	
		private boolean exists(int n[], int index) {
		for(int i=0; i<n.length; i++) {
			if(n[i] == index)
				return true;
		}
		return false;
	}
	
	public void run() {
		System.out.println("---단어 맞추기 시작---");
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			int answerIndex = (int)(Math.random()*v.size());	//0~9 선택
			String eng = v.get(answerIndex).getEnglish();
			
			int example[] = new int [4];
			
			int answerLoc = makeExample(example, answerIndex);
			
			example[answerLoc] = answerIndex;
			
			System.out.println("문제: " + eng + "?");
			for(int i=0; i < example.length; i++) {
				System.out.println("(" + (i+1) + ")" + v.get(example[i]).getKorean() + " ");
			}
			
			System.out.print(">");
			
			int in = sc.nextInt();
			
			in--;
			
			if (in == answerLoc) {
				System.out.println("Good");
			}
			else {
				System.out.println("NO!");
			}
		}

	}
	
	public static void main(String[] args) {
		WordQuiz quiz = new WordQuiz("명품영어");
		quiz.run();
	}

}