import java.awt.*;
import javax.swing.JPanel;

public class Painel_Jogo extends JPanel implements Runnable {

    final int tamanho_original = 16;
    final int escala = 3;
    public final int tamanho = tamanho_original * escala;
    final int linhas = 12;
    final int colunas = 16;
    public final int largura_tela = colunas * tamanho;
    public final int altura_tela = linhas * tamanho;

    Thread jogo_thread;
    Key_Eventos key_eventos = new Key_Eventos();
    Fundo fundo = new Fundo();

    Player player = new Player(this, key_eventos);

    public Painel_Jogo() {
        this.setPreferredSize(new Dimension(largura_tela, altura_tela));
        this.add(fundo);
        this.setDoubleBuffered(true);
        this.addKeyListener(key_eventos);
        this.setFocusable(true);
        
    }
    public void iniciar_jogo() {
        jogo_thread = new Thread(this);
        jogo_thread.start();
    }

    @Override
    public void run() {
        while (true) {
                // Lógica do jogo
                update();
                repaint();
                try {
                    Thread.sleep(16); // Aproximadamente 60 FPS
                } catch (InterruptedException e) {
                    System.out.println("Erro na Thread: " + e.getMessage());
                }
            }
    }
    public void update() {
        player.update();
    }
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        fundo.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        player.draw(g2);
        
        g2.dispose();
    }
}
