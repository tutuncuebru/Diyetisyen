
package Dietitian.Login.Component;

import Utils.ColorPalette;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;

import net.miginfocom.swing.MigLayout;

public class FY_PanelDiyetisyenCover extends javax.swing.JPanel {

    private final MigLayout layout;
    public FY_ButtonV01 btnMenu;
    public Image backgroundImage;
    
    private final String IFilePath = "/Dietitian/Login";

    public FY_PanelDiyetisyenCover() {
        initComponents();
        setOpaque(false);
        layout = new MigLayout("wrap, fill", "[center]", "push[]10[bottom]45");
        setLayout(layout);
        init();
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_diyetisyenGiris.png")).getImage();
    }
    private void init() {
        btnMenu = new FY_ButtonV01();
        btnMenu.setBackground(Color.white);
        btnMenu.setForeground(ColorPalette.DarkGreen);
        btnMenu.setText("Ana menüye dön!");
        add(btnMenu, "w 60%, h 40");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setPreferredSize(new java.awt.Dimension(368, 400));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
    }// </editor-fold>//GEN-END:initComponents

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
