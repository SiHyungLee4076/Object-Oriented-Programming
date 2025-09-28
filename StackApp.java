interface Stack{
	public abstract int length();	// 스택의 개수 리턴
	int capacity();	// 스택의 초기 크기 설정
	String pop();
	boolean push(String val);
}

class StringStack implements Stack {
	//필드
	private String [] element;
	private int tos;
	
	//생성자
	StringStack() {
		element = new String[10];
		tos = -1;
	}
	StringStack(int capacity) {
		element = new String[capacity];
		tos = -1;
	}
	
	//메소드 구현
	public int length() {
		return tos+1;
	}
	public int capacity() {
		return element.length;
	}
	public String pop() {
		//Underflow check
		if (tos == -1) {
			return null;
		}
		else {
			return element[tos--];
		}
		
	}
	public boolean push(String val) {
		//Overflow check
		if (tos == element.length-1)
			return false;
		else {
			tos++;
			element[tos] = val;
			return true;
		}
	}
	
	//추가 메소드 구현 가능
}
public class StackApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringStack ss = new StringStack(5);
		
		//5개를 반복문으로 Scanner 클래스로 압력 받고, 출력하기(pop)
	}

}
