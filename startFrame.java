package 프레임전환;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;

public class startFrame extends JFrame {
    newFrame nf;
    
    public startFrame() {
        super("프레임불러오기");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        setSize(400, 300);
        setVisible(true);
        
        nf = new newFrame(this);
        
        JButton btn = new JButton("new");
        
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nf.setVisible(true);
                dispose();
            }
        });
        
        c.add(btn);
    }

    public static void main(String[] args) {
        new startFrame();
    }
}
