
//상속-상위클래스 정보를 하위클래스에서 재사용-생산성, 품질

class Point {
	private int x, y;
	Point() {
		System.out.println("Point");
	};
	Point(int p) {
		x = y = p;
	}
	public void set(int x, int y) {
		this.x=x; this.y = y;
	}
	public void showPoint() {
		System.out.println("(" + x + "," + y + ")");
	}
}
class ColorPoint extends Point {
	String color;
	ColorPoint() {
		super(100);
		System.out.println("ColorPoint");
	}
	public void setColor(String color) {
		this.color = color;
	}
	public void showColorPoint() {
		System.out.print(color);
		showPoint();
	}
}

public class ColorPointEx {

	public static void main(String[] args) {
		ColorPoint cp = new ColorPoint();
		cp.setColor("red");
		
		//cp.set(10, 20);
		cp.showColorPoint();
	}

}
