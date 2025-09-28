/*package Gambling;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GamblingGameFrame extends JFrame {
    public GamblingGameFrame() {
        super("Open Challenge 10"); // 타이틀
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(new GamePanel()); // GamePanel을 컨텐트팬으로 등록한다.

        setSize(300, 200);
        setVisible(true);
        setLocation(500, 250);

        getContentPane().setFocusable(true);
        getContentPane().requestFocus();
    }

    class GamePanel extends JPanel {
        private JLabel[] label = new JLabel[3];
        private JLabel result = new JLabel("시작합니다.");

        public GamePanel() {
            setLayout(null);

            for (int i = 0; i < label.length; i++) {
                label[i] = new JLabel("0");
                label[i].setSize(60, 30);
                label[i].setLocation(30 + 80 * i, 50);
                label[i].setHorizontalAlignment(JLabel.CENTER);
                label[i].setOpaque(true);
                label[i].setBackground(Color.MAGENTA);
                label[i].setForeground(Color.YELLOW);
                label[i].setFont(new Font("Tahoma", Font.ITALIC, 30));
                add(label[i]);
            }

            result.setSize(200, 20);
            result.setLocation(100, 120);
            add(result);
            

            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyChar() == '\n') {
                        if(thread.isReady()) {
                        	thread.startGambling();
                        }
                    }
                }
            });

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if(thread.isReady()) {
                    	thread.startGambling
                    }
                }
            });
        }
    }

    class GamblingThread extends Thread {
        private JLabel[] label;
        private JLabel result;
        private int delay = 500;
        private boolean gambling = false;

        public GamblingThread(JLabel[] label, JLabel result) {
            this.label = label;
            this.result = result;
        }

        synchronized public void waitForGambling() {
            while (!gambling) {
                try {
                    this.wait();
                } catch (InterruptedException e) {
                    return;
                }
            }
        }

        synchronized public void startGambling() {
            gambling = true;
            this.notify();
        }

        public void run() {
            while (true) {
                waitForGambling();
                try {
                    int x1 = (int) (Math.random() * 5);
                    int x2 = (int) (Math.random() * 5);
                    int x3 = (int) (Math.random() * 5);

                    updateLabel(0, x1);
                    updateLabel(1, x2);
                    updateLabel(2, x3);

                    gambling = false;
                } catch (InterruptedException e) {
                    return;
                }
            }
        }

        private void updateLabel(int index, int value) throws InterruptedException {
            label[index].setForeground(Color.BLUE);
            sleep(delay);
            label[index].setForeground(Color.YELLOW);
            label[index].setText(Integer.toString(value));
        }
    }

    public static void main(String[] args) {
        new GamblingGameFrame();
    }
}
*/