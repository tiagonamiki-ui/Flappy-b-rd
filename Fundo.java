import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class Fundo extends JPanel{
    public BufferedImage fundo;
    public Fundo() {
        try {
            fundo = ImageIO.read(getClass().getResourceAsStream("/src/fundo.jpg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(fundo != null) {
            g.drawImage(fundo, 0, 0, 800, 600, null);
        }
    }

}
