import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

class startPanel extends JPanel {
	private mainFrame win;
	private JButton btn;
	
	startPanel(mainFrame win) {
		this.win = win;
		setLayout(null);
		
		btn = new JButton("게임시작");
		btn.setSize(150, 20);
		btn.setLocation(20, 20);
		add(btn);
		
		btn.addActionListener(new MyActionListener());
	}
	
	class MyActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			win.change("gPanel");
			
		}
	}
}

class gamePanel extends JPanel {
	mainFrame win;
	private JButton btn;
	
	gamePanel(mainFrame win) {
		this.win = win;
		
		setLayout(null);
		setBackground(Color.yellow);
		
		btn = new JButton("돌아가기");
		btn.setSize(150, 20);
		btn.setLocation(200, 200);
		add(btn);
		
		btn.addActionListener(new MyActionListener());
	}
	class MyActionListener implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			win.change("sPanel");
		}
	}
}

public class mainFrame extends JFrame {
	private startPanel sPanel = null;
	private gamePanel gPanel = null;
	
	mainFrame() {
		this.setTitle("Panel Change");
		sPanel = new startPanel(this);
		gPanel = new gamePanel(this);
		
		add(this.sPanel);
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(1280, 720);
		setVisible(true);
	}
	
	// 패널전환 메소드
	public void change(String panelName) {
		if (panelName.equals("sPanel")) {
			getContentPane().removeAll();
			getContentPane().add(sPanel);
			revalidate();
			repaint();
		}
		else {
			getContentPane().removeAll();
			getContentPane().add(gPanel);
			revalidate();
			repaint();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new mainFrame();
	}

}