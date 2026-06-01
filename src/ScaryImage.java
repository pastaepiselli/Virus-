import javax.swing.*;

public class ScaryImage extends JWindow {

    public ScaryImage(){
        super();
        setContentPane(new FlashPanel());
        getContentPane().add(new IAMINDANGER());
        setSize(1920, 1080);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
