package logistics;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

public class Logistics extends JFrame {
    private JLabel logoLabel;
    private ImageIcon backgroundImageIcon;

    public Logistics() {
        setTitle("Delivery System");
        setSize(1000, 600);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        backgroundImageIcon = new ImageIcon("greenbg.png");
        
        ImageIcon logoIcon = new ImageIcon("DELIVER-EASE.png");
        logoLabel = new JLabel(logoIcon);
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        logoLabel.setVerticalAlignment(SwingConstants.CENTER);

        setContentPane(new JLabel(backgroundImageIcon));
        
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(logoLabel, BorderLayout.CENTER);
        
        Timer timer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fadeOut();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    private void fadeOut() {
        Timer timer = new Timer(20, new ActionListener() {
            private float alpha = 1f;

            @Override
            public void actionPerformed(ActionEvent e) {
                alpha -= 0.02f; 
                if (alpha <= 0f) {
                    ((Timer) e.getSource()).stop();
                    showLoginPage();
                }
                logoLabel.setIcon(setAlpha(logoLabel.getIcon(), alpha));
                ((JLabel) getContentPane()).setIcon(setAlpha(backgroundImageIcon, alpha));
                repaint();
            }
        });
        timer.start();
    }

    private Icon setAlpha(Icon icon, float alpha) {
        Image image = ((ImageIcon) icon).getImage();
        BufferedImage img = new BufferedImage(image.getWidth(null), image.getHeight(null), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = img.createGraphics();
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        g2d.drawImage(image, 0, 0, null);
        g2d.dispose();
        return new ImageIcon(img);
    }
    private void showLoginPage() {
        new loginpage().setVisible(true);
        dispose();

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Logistics().setVisible(true);
            }
        });
    }
}
