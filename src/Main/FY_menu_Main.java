package Main;

import com.formdev.flatlaf.FlatLightLaf;
import Main.Utils.FY_ButtonV01;
import Main.Utils.FY_ColorPalette;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import net.miginfocom.swing.MigLayout;
import Advisee.LoginAndSignUp.FY_LoginAndSignUp;
import Dietitian.Login.FY_diyetisyen_login_Main;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class FY_menu_Main extends javax.swing.JFrame {
    
  
    public FY_menu_Main() {
        initComponents();
        init();
        initLogin();
    }
    
private void initLogin() { 
    setLayout(new MigLayout("wrap","push[center]push","push[]8[]90[bottom]60"));

    FY_ButtonV01 btnkullanici = new FY_ButtonV01();
    btnkullanici.setBackground(FY_ColorPalette.LightBlue);
    btnkullanici.setForeground(new Color(250, 250, 250));
    btnkullanici.setText("Kullanıcı Giriş");
    add(btnkullanici, "w 20%, h 50, gapleft 400px");
     btnkullanici.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            FY_LoginAndSignUp kullaniciGirisForm = new FY_LoginAndSignUp();
            kullaniciGirisForm.setVisible(true);
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnkullanici);
            currentFrame.dispose();
        }
    });

    FY_ButtonV01 btndiyetisyen = new FY_ButtonV01();
    btndiyetisyen.setBackground(FY_ColorPalette.LightBlue);
    btndiyetisyen.setForeground(new Color(250, 250, 250));
    btndiyetisyen.setText("Diyetisyen Giriş");
    btndiyetisyen.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            FY_diyetisyen_login_Main diyetisyenGirisForm = new  FY_diyetisyen_login_Main();
            diyetisyenGirisForm.setVisible(true);
            JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(btnkullanici);
            currentFrame.dispose();
        }
    });
    add(btndiyetisyen, "w 20%, h 50, gapleft 400px"); 
}



     private void init() {
        setContentPane(new FY_JPanel_Menu()); 
        setSize(1000, 500); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException e) {
            System.out.println(e);
        }
        
        java.awt.EventQueue.invokeLater(() -> {
            new FY_menu_Main().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
