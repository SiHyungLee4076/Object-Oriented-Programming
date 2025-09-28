import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GBBFrameImage extends JFrame{
	//필드-이미지, 메시지문자열
	private ImageIcon[] gbbImage = {
			new ImageIcon("./images/gawi.jpg"),
			new ImageIcon("./images/bawi.jpg"),
			new ImageIcon("./images/bo.jpg")
			
	};
	private static String SAME = "Same!!!";
	private static String ME_WIN = "Me!!!";
	private static String COM_WIN = "Computer!!!";
	
	//패널 객체
	private MenuPanel menupanel = new MenuPanel();
	private GamePanel gamepanel = new GamePanel();
	
	//생성자
	public GBBFrameImage() {
		super("가위/바위/보 게임");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Container c = getContentPane();
		c.setLayout(new BorderLayout());
		add(menupanel, BorderLayout.NORTH);
		add(gamepanel, BorderLayout.CENTER);
		
		setSize(400, 300);
		setVisible(true);
	}
	
	//메소드
	
	//이벤트리스너 인터페이스 구현
	class MyActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			JButton btn = (JButton)e.getSource();
			
			int computerPart = (int)(Math.random()*3);
			
			String winner = SAME;
			
			if((btn.getIcon() == gbbImage[0] && computerPart == 2) || 
			   (btn.getIcon() == gbbImage[1] && computerPart == 0) || 
			   (btn.getIcon() == gbbImage[2] && computerPart == 1))
				winner = ME_WIN;
			else if((btn.getIcon() == gbbImage[0] && computerPart == 1) || 
					(btn.getIcon() == gbbImage[1] && computerPart == 2) || 
					(btn.getIcon() == gbbImage[2] && computerPart == 0))
						winner = COM_WIN;
			else
				winner = SAME;
			
			gamepanel.draw(btn.getIcon(), gbbImage[computerPart], winner);
		}
	}

	//패널 클래스
	class MenuPanel extends JPanel {
		//필드-버튼3개
		private JButton[] gbbBtn = new JButton[3];
		
		//생성자
		MenuPanel() {
			setBackground(Color.GRAY);
			for(int i=0; i < gbbBtn.length; i++) {
				gbbBtn[i] = new JButton(gbbImage[i]);
				add(gbbBtn[i]);
				//gbbBtn[i].addActionListener(이벤트객체);
				gbbBtn[i].addActionListener(new MyActionListener());
			}
		}
	}
	
	class GamePanel extends JPanel {
		//필드
		private JLabel me = new JLabel("me~");
		private JLabel com = new JLabel("com~");
		private JLabel winner = new JLabel("who??");
		
		//생성자
		GamePanel() {
			setBackground(Color.yellow);
			add(me);
			add(winner);
			add(com);
		}
		
		public void draw(Icon myImage, Icon comImage, String w) {
			me.setIcon(myImage);
			com.setIcon(comImage);
			winner.setText(w);
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new GBBFrameImage();
	}

}
