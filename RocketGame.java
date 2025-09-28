/*import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RocketGame extends JFrame{
	public RocketGame() {
		setTitle("슈팅게임");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		GamePanel p = new GamePanel();
		setContentPane(p);
		setSize(300,300);
		setResizable(false);
		setVisible(true);
		p.startGame();
	}
	
	public static void main(String [] args) {
		new RocketGame();
	}
}

class GamePanel extends JPanel {
	private BirdThread birdThread=null;
	private JLabel launcherLabel = new JLabel();
	private JLabel rocketLabel = new JLabel();
	private JLabel birdLabel;
	
	public GamePanel() {
		setLayout(null);
	
		launcherLabel.setSize(40,40);
		launcherLabel.setOpaque(true);
		launcherLabel.setBackground(Color.BLACK);

		ImageIcon img = new ImageIcon("images/bird.png");
		birdLabel = new JLabel(img);
		birdLabel.setSize(img.getIconWidth(),img.getIconWidth());

		rocketLabel.setSize(10,10);
		rocketLabel.setOpaque(true);
		rocketLabel.setBackground(Color.RED);
		
		add(launcherLabel);
		add(birdLabel);
		add(rocketLabel);
		
		// 이 패널에 마우스를 클릭하면 baseLabel이 키 입력을 받을 수 있도록 포커스를 

	}
	
	public void startGame() {
		launcherLabel.setLocation(this.getWidth()/2-20, this.getHeight()-40);
		rocketLabel.setLocation(this.getWidth()/2 - 5, this.getHeight()-50);			
		birdLabel.setLocation(0, 0);
		
		birdThread = new BirdThread(birdLabel);
		birdThread.start();
		
		launcherLabel.setFocusable(true);
		launcherLabel.requestFocus(); // 키보드 입력을 받도록 포커스 강제 지정		
		launcherLabel.addKeyListener(new KeyAdapter() {
			RocketThread  rocketThread = null;
			
			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyChar() == '\n') {
					if(rocketThread==null || !rocketThread.isAlive()) {
						rocketThread = new RocketThread(rocketLabel, birdLabel, birdThread);
						rocketThread.start();
					}
				}
			}
		});
	}
	
	class BirdThread extends Thread {
		private JComponent bird;
		public BirdThread(JComponent bird) {
			this.bird = bird;
			bird.setLocation(0, 0);
			bird.getParent().repaint();
		}	
		
		@Override
		public void run() {
			while(true) {
				int x = bird.getX()+5;
				int y = bird.getY();
				if(x > GamePanel.this.getWidth()) 
					bird.setLocation(0,0);
				else 
					bird.setLocation(x, y);

				bird.getParent().repaint();
				try {
					sleep(20);
				}
				catch(InterruptedException e) {
					// the case of hit by a bullet
					bird.setLocation(0, 0);
					bird.getParent().repaint();
					try {
						sleep(500); // 0.5�� ��ٸ� �Ŀ� ����Ѵ�.
					}catch(InterruptedException e2) {}					
				}
			}
		}			
	}
	
	class RocketThread extends Thread {
		private JComponent rocket, bird;
		private Thread birdThread;
		public RocketThread(JComponent rocket, JComponent bird, Thread birdThread) {
			this.rocket = rocket;
			this.bird = bird;
			this.birdThread = birdThread;				
		}
		
		@Override
		public void run() {
			while(true) {
				// 명중하였는지 확인
				if(hit()) {
					birdThread.interrupt();
					rocket.setLocation(rocket.getParent().getWidth()/2 - 5, rocket.getParent().getHeight()-50);						
					return;
				}
				else {
					int x = rocket.getX() ;
					int y = rocket.getY() - 5;
					if(y < 0) {
						rocket.setLocation(rocket.getParent().getWidth()/2 - 5, rocket.getParent().getHeight()-50);
						rocket.getParent().repaint();
						return; // thread ends
					}
					rocket.setLocation(x, y);
					rocket.getParent().repaint();
				}
				try {
					sleep(20);
				}
				catch(InterruptedException e) {}
			}
		}
		
		private boolean hit() {
			if(targetContains(rocket.getX(), rocket.getY()) || 
					targetContains(rocket.getX() + rocket.getWidth() - 1, rocket.getY()) ||
					targetContains(rocket.getX() + rocket.getWidth() - 1, rocket.getY()+rocket.getHeight() - 1) ||
					targetContains(rocket.getX(), rocket.getY()+rocket.getHeight() - 1))
				return true;
			else
				return false;					
		}
		
		private boolean targetContains(int x, int y) {
			if(((bird.getX() <= x) && (bird.getX() + bird.getWidth() - 1 >= x)) &&
					((bird.getY() <= y) && (bird.getY() + bird.getHeight() - 1 >= y))) {
				return true;
			}
			else
				return false;
			
		}
	}	
}*/