import javax.swing.JFrame;

public class Jogo {
    
    Jogo(){

        JFrame frame = new JFrame("Jogo de Plataforma");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Painel_Jogo painel = new Painel_Jogo();
        frame.add(painel);

        painel.iniciar_jogo();
        
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        
}
    public static void main(String[] args) {
        new Jogo();
    }
}
