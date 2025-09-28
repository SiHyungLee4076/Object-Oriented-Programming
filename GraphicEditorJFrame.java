/*import java.util.Scanner;
import java.awt.*;
import javax.swing.*;

abstract class Shape { // 추상클래스
	//필드
	private Shape next;
		
	//생성자
	Shape() { 
		next = null;
	}

    public void setNext(Shape obj) {
        next = obj;
    }

    public Shape getNext() {
        return next;
    }

    abstract void draw(Graphics g, int x, int y); // 추상메소드
}

class Line extends Shape {
    Line() { }
    void draw(Graphics g, int x, int y) {
        g.drawString("Line", x, y);
    }
}

class Circle extends Shape {
    Circle() { }
    void draw(Graphics g, int x, int y) {
        g.drawString("Circle", x, y);
    }
}

class Rect extends Shape {
    Rect() { }
    void draw(Graphics g, int x, int y) {
        g.drawString("Rect", x, y);
    }
}

class GraphicEditor extends JPanel {
    private Shape start = null, end = null;
    private Scanner sc = new Scanner(System.in);
    private int xpos = 20, ypos = 20;

    public void run(Graphics g) {
        System.out.println("그래픽 에디터 Beauty Graphic Editor를 실행합니다.");
        g.drawString("그래픽 에디터 Beauty Graphic Editor를 실행합니다.", xpos, ypos);
        ypos += 20;

        while (true) {
            System.out.print("삽입(1), 삭제(2), 모두 출력(3), 종료(4)>>");
            g.drawString("삽입(1), 삭제(2), 모두 출력(3), 종료(4)>>", xpos, ypos);
            ypos += 20;
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // 삽입
                    System.out.print("Line(1), Rect(2), Circle(3)>>");
                    g.drawString("Line(1), Rect(2), Circle(3)>>", xpos, ypos);
                    ypos += 20;
                    int type = sc.nextInt();
                    insert(g, type);
                    break;
                case 2: // 삭제
                    System.out.print("삭제할 도형의 위치>>");
                    g.drawString("삭제할 도형의 위치>>", xpos, ypos);
                    ypos += 20;
                    int pos = sc.nextInt();
                    delete(g, pos);
                    break;
                case 3: // 출력
                    Shape p = start;
                    if (p == null) {
                        System.out.println("출력할 도형이 없습니다.");
                        g.drawString("출력할 도형이 없습니다.", xpos, ypos);
                        ypos += 20;
                    } else {
                        int count = 0; // 출력된 도형 수 카운트
                        int drawY = ypos; // 도형 출력 시작 위치
                        while (p != null) {
                            p.draw(g, xpos, drawY); // 도형 그리기
                            drawY += 20; // 다음 도형 y좌표 조정
                            p = p.getNext();
                            count++;
                        }
                        if (count >= 1) {
                            ypos += 20 * count;
                        }
                    }
                    break;
                case 4: // 종료
                    System.out.println("Beauty Graphic Editor를 종료합니다.");
                    g.drawString("Beauty Graphic Editor를 종료합니다.", xpos, ypos);
                    return;
                default:
                    System.out.println("잘못된 입력입니다. 다시 입력해주세요.");
                    g.drawString("잘못된 입력입니다. 다시 입력해주세요.", xpos, ypos);
                    ypos += 20;
                    break;
            }
        }
    }

    private void insert(Graphics g, int type) {
        Shape obj = null;
        switch (type) {
            case 1: // 선
                obj = new Line();
                break;
            case 2: // 원
                obj = new Circle();
                break;
            case 3: // 사각형
                obj = new Rect();
                break;
            default:
                System.out.println("잘못된 입력입니다. 다시 입력해주세요.");
                g.drawString("잘못된 입력입니다. 다시 입력해주세요.", xpos, ypos);
                ypos += 20;
                return;
        }
        if (start == null) {
            start = end = obj;
        } else {
            end.setNext(obj);
            end = obj;
        }
    }

    private void delete(Graphics g, int pos) {
        Shape nowObj = start;
        Shape previousObj = null;

        if (nowObj == null) {
            System.out.println("삭제할 수 없습니다.");
            g.drawString("삭제할 수 없습니다.", xpos, ypos);
            ypos += 20;
            return;
        }

        for (int i = 1; i < pos; i++) {
            if (nowObj.getNext() == null) {
                System.out.println("삭제할 수 없습니다.");
                g.drawString("삭제할 수 없습니다.", xpos, ypos);
                ypos += 20;
                return;
            }
            previousObj = nowObj;
            nowObj = nowObj.getNext();
        }

        if (nowObj == start) {
            start = start.getNext();
        } else if (nowObj == end) {
            end = previousObj;
            if (previousObj != null) {
                previousObj.setNext(null);
            }
        } else {
            previousObj.setNext(nowObj.getNext());
        }

        System.out.println("삭제되었습니다.");
        g.drawString("삭제되었습니다.", xpos, ypos);
        ypos += 20;
    }
}

public class GraphicEditorJFrame extends JFrame {
    public GraphicEditorJFrame() {
        super("GraphicEditor");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        GraphicEditorJFrame frame = new GraphicEditorJFrame();
        GraphicEditor ge = new GraphicEditor();
        Graphics g = frame.getGraphics();
        ge.run(g);
    }
}*/