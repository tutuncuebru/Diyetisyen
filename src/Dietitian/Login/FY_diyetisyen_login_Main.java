package Dietitian.Login;

import Dietitian.Dashboard.FY_diyetsiyen_giris_Main;
import Dietitian.Login.Component.FY_PanelDiyetisyenCover;
import Dietitian.Login.Component.FY_PanelDiyetisyenLogin;
import Main.FY_menu_Main;
import Database.Services.DietitianService;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import net.miginfocom.swing.MigLayout;


public class FY_diyetisyen_login_Main extends javax.swing.JFrame {
    private MigLayout layout; 
    private FY_PanelDiyetisyenCover cover; 
    private FY_PanelDiyetisyenLogin panelLogin;

    private final double coverSize = 50;
    private final double loginSize = 50;
    
    private DietitianService dietitianService = null;

    public FY_diyetisyen_login_Main() {
        this.dietitianService = new DietitianService();
        initComponents();
        init();
        setupEventListeners();
    }

    private void init() {
        layout = new MigLayout("fill, insets 0");
        cover = new FY_PanelDiyetisyenCover();
        panelLogin = new FY_PanelDiyetisyenLogin();

        Main_LayeredPane.setLayout(layout);
        Main_LayeredPane.add(cover, "width " + coverSize + "%, pos 1al 0 n 100%");
        Main_LayeredPane.add(panelLogin,"width " + loginSize + "%, pos 0al 0 n 100%");
    }
    
    private void setupEventListeners(){
        this.cover.btnMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                FY_menu_Main kullaniciGirisForm = new FY_menu_Main();
                kullaniciGirisForm.setVisible(true);

                JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(cover.btnMenu);
                currentFrame.dispose();
            }
        });
        
        this.panelLogin.btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = panelLogin.txtUsername.getText();
                String password = String.valueOf(panelLogin.txtPassword.getPassword());

                if (dietitianService.loginDietitian(username, password)) {
                    JOptionPane.showMessageDialog(null, "Başarılı bir şekilde giriş yapıldı.", "Diyetisyen Girişi", JOptionPane.INFORMATION_MESSAGE);
                    // Diyetisyen id`sinin çekilip gönderildiği kod
                    int dietitian_id = dietitianService.getIdByDietitianUsername(username);
                    FY_diyetsiyen_giris_Main fY_diyetsiyen_giris_Main = new FY_diyetsiyen_giris_Main(dietitian_id);
                    fY_diyetsiyen_giris_Main.setVisible(true);

                    JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panelLogin.btnLogin);
                    currentFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Kullanıcı adı veya şifresi hatalı!", "Diyetisyen Girişi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Main_LayeredPane = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        Main_LayeredPane.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout Main_LayeredPaneLayout = new javax.swing.GroupLayout(Main_LayeredPane);
        Main_LayeredPane.setLayout(Main_LayeredPaneLayout);
        Main_LayeredPaneLayout.setHorizontalGroup(
            Main_LayeredPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1000, Short.MAX_VALUE)
        );
        Main_LayeredPaneLayout.setVerticalGroup(
            Main_LayeredPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Main_LayeredPane)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Main_LayeredPane)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

   
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new FY_diyetisyen_login_Main().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane Main_LayeredPane;
    // End of variables declaration//GEN-END:variables
}
