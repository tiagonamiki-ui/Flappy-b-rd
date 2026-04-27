import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Player extends Entidade {

    Painel_Jogo painel;
    Key_Eventos key_eventos;
    boolean subindo= false;
    int y0;
    double tempo = 0.1;

    public Player(Painel_Jogo painel , Key_Eventos key_eventos) {
        this.painel = painel;
        this.key_eventos = key_eventos;
        setDefaultValues();
        getPlayerImage();
    }
    
    public void setDefaultValues() {
        x = 150;
        y = 100;
        velocidade = 10;
    }

    public void getPlayerImage() {
        try {
        
                passaro1 = ImageIO.read(getClass().getResourceAsStream("/src/passaro1.1.png"));   
                passaro2 = ImageIO.read(getClass().getResourceAsStream("/src/passaro2.png"));
                passaro3 = ImageIO.read(getClass().getResourceAsStream("/src/passaro3.png"));

            } catch (Exception e) {
            e.printStackTrace();
        }
        }
    public void update() { 
        if(key_eventos.cima) {
            y0 = y;
            y -= velocidade ;
            subindo = true;
            if(y <= y0 - velocidade){
                subindo = false;
                tempo = 0.3;
            }
            
            }
        if(!subindo) {
            tempo += 0.1;
            y += 1.5+(tempo*tempo)/10;
            
            if(y >= painel.altura_tela - painel.tamanho) {
                y = painel.altura_tela - painel.tamanho;
                
                this.dispose();
            }
        }
    }
    
    public void dispose() {
        // Lógica para encerrar o jogo ou reiniciar
        JOptionPane.showMessageDialog(painel, "Game Over!");
        System.exit(0); // Encerra o programa

    }
    public void draw(Graphics2D g) {
        BufferedImage image = null; // Substitua por sua imagem real
        if(y > y0 && y < y0 + 20) {
            image = passaro2;
        }
        else if(y >= y0 + 20) {
            image = passaro3;
        }
        else {
            image = passaro1;
        }
         
        g.drawImage(image, x, y, painel.tamanho, painel.tamanho, null);
    }
}
