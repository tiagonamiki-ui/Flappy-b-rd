import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Key_Eventos implements KeyListener {
    public boolean cima;
    
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        
        if (codigo == KeyEvent.VK_SPACE) {
            cima = true;
        }
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
       
        if (codigo == KeyEvent.VK_SPACE) {
            cima = false;
        }
        
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
    }
}