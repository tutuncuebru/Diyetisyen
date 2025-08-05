package Advisee.LoginAndSignUp.Component;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JLayeredPane;


// Bu sınıf, danışan kayıt panellerinin ve giriş panelinin birleştirilmesini sağlar.
public class FY_PanelRight extends JLayeredPane{
    
    private ActionListener event;
    
    public FY_PanelRegisterFirst panelRegisterFirst = new FY_PanelRegisterFirst();
    public FY_PanelRegisterSecond panelRegisterSecond = new FY_PanelRegisterSecond();
    public FY_PanelRegisterThird panelRegisterThird =  new FY_PanelRegisterThird();
    
    public FY_PanelLogin panelLogin = new FY_PanelLogin();
    
    public FY_PanelRight() {
        initComponents();
        init();
    }
    
    // Danışan kayıt ve giriş sayfasının yan tarafında bulunan panelin nesnelerinin oluşturulması
    public final void init(){
        add(panelLogin);
        add(panelRegisterFirst);
        add(panelRegisterSecond);
        add(panelRegisterThird);
        
        setupEventListeners();
        
        panelLogin.setVisible(true);
        panelRegisterFirst.setVisible(false);
        panelRegisterSecond.setVisible(false);
        panelRegisterThird.setVisible(false);
    }
    
    
    // Oluşabilecek button tıklama olaylarının tetiklenmesi
    private void setupEventListeners(){
        panelRegisterFirst.btnContinue.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        panelRegisterSecond.btnContinue.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        panelRegisterSecond.btnPrev.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        panelRegisterThird.btnSignUp.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        panelRegisterThird.btnPrev.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
        panelLogin.btnLogin.addActionListener((ActionEvent e) -> {
            event.actionPerformed(e);
        });
    }
    
    // Giriş ve kayıt kısmı arasında geçiş yapmayı sağlayan metot
    public void showLoginAndRegister(boolean show){
        panelRegisterThird.setVisible(false);
        panelRegisterSecond.setVisible(false);
        panelRegisterFirst.setVisible(show);
        panelLogin.setVisible(!show);
    }
    
    // 1.Kayıt ve 2.kayıt paneli arasında geçiş yapmayı sağlayan metot
    public void showRegisterFirstAndSecond(boolean show){
        panelLogin.setVisible(false);
        panelRegisterFirst.setVisible(show);
        panelRegisterSecond.setVisible(!show);
    }
    
    // 2.Kayıt ve 3.kayıt paneli arasında geçiş yapmayı sağlayan metot
    public void showRegisterSecondAndThird(boolean show){
        panelLogin.setVisible(false);
        panelRegisterFirst.setVisible(false);
        panelRegisterSecond.setVisible(show);
        panelRegisterThird.setVisible(!show);
    }
    
    // Yapilan tetiklenmenin yakalanmasini sağlayan metot
    public void addEvent(ActionListener event) {
        this.event = event;
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(368, 400));
        setLayout(new java.awt.CardLayout());
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
