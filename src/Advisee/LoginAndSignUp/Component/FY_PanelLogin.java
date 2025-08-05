package Advisee.LoginAndSignUp.Component;

import Utils.ColorPalette;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import Advisee.LoginAndSignUp.Utils.Passwordfield.FY_PasswordFieldV01;
import Advisee.LoginAndSignUp.Utils.Textfield.FY_TextFieldV01;
import Advisee.Models.AdviseeLoginModel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;

public class FY_PanelLogin extends JPanel{
    public FY_TextFieldV01 txtUsername;
    public FY_PasswordFieldV01 txtPassword;
    public FY_ButtonV01 btnLogin;
    private final Image backgroundImage;
    
    private final String IFilePath = "/Advisee/LoginAndSignUp";
    
    public FY_PanelLogin(){
        setLayout(new MigLayout("wrap","push[center]push","push[]5[]90[bottom]60"));
        setBackground(new Color(255,255,255));
        initComponents();
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_logo_login.png")).getImage();
    }
    
    // Danışan giriş paneli nesnelerinin oluşturulması
     private void initComponents() {
        txtUsername = new FY_TextFieldV01();
        txtUsername.setSuffixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_username.png")));
        txtUsername.setHint("Kullanıcı Adı");

        txtPassword = new FY_PasswordFieldV01();
        txtPassword.setSuffixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_password.png")));
        txtPassword.setHint("Şifre");
        btnLogin = new FY_ButtonV01();
        btnLogin.setBackground(ColorPalette.LightBlue);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setText("Giriş Yap");
        addPanelItem();
    }

    // Oluşturulan panele nesnelerin eklenmesini sağlayan metod
    private void addPanelItem(){
        add(txtUsername,"w 71%"); 
        add(txtPassword,"w 71%");
        add(btnLogin,"w 50%, h 40");
    }
    
    // Sayfadaki verileri oluşturulan modele göre geri döndüren fonksiyon
    public AdviseeLoginModel getData(){
        return new AdviseeLoginModel(txtUsername.getText(), String.valueOf(txtPassword.getPassword()));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
