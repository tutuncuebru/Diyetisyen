package Advisee.LoginAndSignUp.Component;

import Utils.ColorPalette;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;
import javax.swing.JPanel;

public class FY_PanelLeft extends JPanel {
    
    private ActionListener event;
    private final MigLayout layout;
    public FY_ButtonV01 btnChangePanel;
    public FY_ButtonV01 btnHome;
    public Image backgroundImage;
    
    private final String IFilePath = "/Advisee/LoginAndSignUp";
    

    public FY_PanelLeft() {
        initComponents();
        setOpaque(false);
        layout = new MigLayout("wrap, fill", "[center]", "push[]10[bottom]45");
        setLayout(layout);
        init();
        setupEventListeners();
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_logo_right.png")).getImage();
    }
    
    // Danışan kayıt ve giriş sayfasının yan tarafında bulunan panelin nesnelerinin oluşturulması
    private void init() {
        btnChangePanel = new FY_ButtonV01();
        btnChangePanel.setBackground(Color.WHITE);
        btnChangePanel.setForeground(ColorPalette.DarkGreen);
        btnChangePanel.setText("Henüz bir hesabım yok!");
        
        btnHome = new FY_ButtonV01();
        btnHome.setBackground(Color.white);
        btnHome.setForeground(ColorPalette.DarkGreen);
        btnHome.setText("Ana menüye dön!");
        
        add(btnChangePanel, "w 60%, h 40");
        add(btnHome, "w 60%, h 40");
    }
    
    // Oluşabilecek button tıklama olaylarının tetiklenmesi
    private void setupEventListeners(){
        btnChangePanel.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        btnHome.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setPreferredSize(new java.awt.Dimension(368, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 453, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 432, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
    
    // Yapilan tetiklenmenin yakalanmasini sağlayan metot
    public void addEvent(ActionListener event) {
        this.event = event;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
