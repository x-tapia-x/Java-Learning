package gestoresDeDisposición.CardLayout;

import java.awt.*;  
import java.awt.event.*;  
import javax.swing.*;  

public class EjemploCardLayout3_PrimeroAntesDespuesUltimo extends JFrame {  
    CardLayout cardLayout;  
    JPanel panelTarjetas;  
    JButton btnFirst, btnNext, btnPrevious, btnLast;  
    int currentCard = 1;  

    EjemploCardLayout3_PrimeroAntesDespuesUltimo() {  
        setTitle("Ejemplo de CardLayout");  
        setSize(400, 200);  

        // Creando el panel principal con CardLayout
        cardLayout = new CardLayout();  
        panelTarjetas = new JPanel(cardLayout);  

        // Creando paneles para cada tarjeta
        JPanel tarjeta1 = new JPanel();
        tarjeta1.add(new JLabel("Tarjeta 1"));
        JPanel tarjeta2 = new JPanel();
        tarjeta2.add(new JLabel("Tarjeta 2"));
        JPanel tarjeta3 = new JPanel();
        tarjeta3.add(new JLabel("Tarjeta 3"));
        JPanel tarjeta4 = new JPanel();
        tarjeta4.add(new JLabel("Tarjeta 4"));

        // Añadiendo tarjetas al panel
        panelTarjetas.add(tarjeta1, "1");  
        panelTarjetas.add(tarjeta2, "2");  
        panelTarjetas.add(tarjeta3, "3");  
        panelTarjetas.add(tarjeta4, "4");  

        // Panel de botones
        JPanel panelBotones = new JPanel();  
        btnFirst = new JButton("First");
        btnPrevious = new JButton("<-");
        btnNext = new JButton("->");
        btnLast = new JButton("Last");

        // Añadiendo botones al panel de botones
        panelBotones.add(btnFirst);
        panelBotones.add(btnPrevious);
        panelBotones.add(btnNext);
        panelBotones.add(btnLast);

        // Añadiendo ActionListeners a los botones
        btnFirst.addActionListener(e -> cardLayout.first(panelTarjetas));  
        btnPrevious.addActionListener(e -> cardLayout.previous(panelTarjetas));  
        btnNext.addActionListener(e -> cardLayout.next(panelTarjetas));  
        btnLast.addActionListener(e -> cardLayout.last(panelTarjetas));  

        // Añadiendo todo al frame
        getContentPane().add(panelTarjetas, BorderLayout.CENTER);  
        getContentPane().add(panelBotones, BorderLayout.SOUTH);  
    }  

    public static void main(String[] args) {  
        EjemploCardLayout3_PrimeroAntesDespuesUltimo frame = new EjemploCardLayout3_PrimeroAntesDespuesUltimo();  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        frame.setVisible(true);  
    }  
}