
class Shape {
	String name;
	void draw() {
		System.out.println("shape");
	}
}
class Circle extends Shape {
	void draw() {
		System.out.println("Circle");
	}
}
class Rect extends Shape {
	void draw() {
		System.out.println("Rect");
	}
}

public class GraphicEditeorEx {

	public static void main(String[] args) {
		Shape s = new Shape();	//동격
		Circle c = new Circle();	//동격
		s.draw();
		c.draw();
		
		s = new Circle();	//업캐스팅
		s.draw();	//오버라이딩
	}

}
