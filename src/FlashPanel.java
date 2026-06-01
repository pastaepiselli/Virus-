import javax.swing.*;
import java.awt.*;

public class FlashPanel extends JPanel {

    private final Image image = new ImageIcon("assets/images/uncanny.jpg").getImage();

    private float alpha = 0f;
    private boolean increasing = true;

    public FlashPanel() {
        Timer timer = new Timer(5, e -> {
            if (increasing) {
                alpha += 0.05f;
                if (alpha >= 1f) {
                    alpha = 1f;
                    increasing = false;
                }
            } else {
                alpha -= 0.05f;

                if (alpha <= 0f) {
                    alpha = 0f;
                    increasing = true;
                }
            }

            repaint();
        });
        timer.start();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        g2.setComposite(
                AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        alpha
                )
        );

        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setComposite(
                AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        1f
                )
        );
    }
}