/*import java.util.Scanner;

abstract class Shape {	// 추상클래스
	//필드
	private Shape next;
	//생성자
	Shape() { next = null; }
	public void setNext(Shape obj) {next = obj;}
	public Shape getNext() { return next; }
	abstract void draw();	// 추상메소드
}
class Circle extends Shape {
	Circle() { }
	void draw() { System.out.println("Circle"); }
}
class Rect extends Shape {
	Rect() { }
	void draw() {
		System.out.println("Rect");
	}
}
class GraphicEditor {
	private String name;
	private Shape start = null, end = null;
	private Scanner sc = new Scanner(System.in);
	GraphicEditor(String name) {
		this.name = name;
	}
	public void run() {
		//모든 동작 처리
		System.out.println(name + "프로그램 가동합니다.");
		System.out.print("삽입1, 삭제2, 출력3, 종료4>>");
		int choice = 0, type;
		choice = sc.nextInt();
		
		switch(choice) {
		case 1:	// 삽입
			System.out.println("원1, 사각형2>>");
			type = sc.nextInt();
			insert(type);
			break;
		case 2:	// 삭제
			break;
		case 3:	// 출력
			Shape p = start;
			while( p != null) {
				p.draw(); 	// 업캐스팅, 오버라이딩, 서브클랙스의 메소드 수정
				p = p.getNext();
			}
			break;
		case 4:	// 종료
			break;
		default:
			break;
		}
	}
	private void insert(int type) {
		//객체 생성
		Shape obj = null;
		switch(type) {
		case 1: //원
			obj = new Circle();
			break;
		case 2:	//사각형
			obj = new Rect();
			break;
		}
		//리스트에 연결
		if (start == null) {	// 첫번째 노드가 삽입되는 경우
			start = end = obj;
		}
		else {	// 두번째 부터~~
			end.setNext(obj);
			end = obj;
		}
	}
}
public class GraphicEditorEx {

	public static void main(String[] args) {
		GraphicEditor ge = new GraphicEditor("그림판");
		ge.run();
	}

}*/