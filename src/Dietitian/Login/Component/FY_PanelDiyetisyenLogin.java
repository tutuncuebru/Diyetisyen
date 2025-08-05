package Dietitian.Login.Component;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;

public class FY_PanelDiyetisyenLogin extends JPanel {
    private final Image backgroundImage;
    public Advisee.LoginAndSignUp.Utils.Textfield.FY_TextFieldV01 txtUsername;
    public Advisee.LoginAndSignUp.Utils.Passwordfield.FY_PasswordFieldV01 txtPassword;
    public Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01 btnLogin;
    
    
    private final String IFilePath = "/Dietitian/Login";
    
    public FY_PanelDiyetisyenLogin() {
        setLayout(new MigLayout("wrap","push[center]push","push[]5[]90[bottom]60"));
        setBackground(new Color(255,255,255));
        initComponents();
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_logo_login.png")).getImage();     
    }
    
    private void initComponents() {

        txtUsername = new Advisee.LoginAndSignUp.Utils.Textfield.FY_TextFieldV01();
        txtUsername.setPrefixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_user.png")));
        txtUsername.setHint("Kullanıcı Adı");

        // Diğer bileşenleri ekledik
        txtPassword = new Advisee.LoginAndSignUp.Utils.Passwordfield.FY_PasswordFieldV01();
        txtPassword.setPrefixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_pass.png")));
        txtPassword.setHint("Şifre");

        btnLogin = new Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01();
        btnLogin.setBackground(new Color(7, 164, 121));
        btnLogin.setForeground(new Color(250, 250, 250));
        btnLogin.setText("Giriş Yap");
        
        // Bileşenleri panele ekledik
        add(txtUsername, "w 60%,wrap");
        add(txtPassword, "w 60%,wrap");
        add(btnLogin, "w 40%, h 40");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
     }
}
