
public class Circle {
	//클랙스 = 특성, 상태 + 동작, 행위
	//클래스 = 멤버변수 + 멤버함수(C++)
	//클래스 = 필드(변수) + 메소드(함수)
	
	//1)특성, 필드, 변수 선언 => 명사(형용사)
	int radius;
	String name;
	
	//2)메서드, 기능, 함수 => 동사
	double getArea() {
		return 3.14*radius*radius;
	}
	
	//3)생성자 메소드-클래스 이름과 같음, 리턴값 없음, 여러개 만들 수 있음
	//하는일 - 변수를 초기화하는 일, 불라불라~(많은 일을 함)
	Circle() { }
	
	public static void main(String[] args) {
		//객체 생성
		//클래스명 레퍼런스변수이름 = new 생성자메소드()
		Circle pizza = new Circle();
		
		//Scanner 클래스를 이용하여 피자의 이름을
		//name 필드에 입력 받은 후 출력해 보세요.
		pizza.radius = 10;
		System.out.println("원의 면적은 " + pizza.getArea());
	}

}
