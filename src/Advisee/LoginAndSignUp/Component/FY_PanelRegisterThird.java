package Advisee.LoginAndSignUp.Component;

import Advisee.Models.AdviseeCreateThirdModel;
import Utils.ColorPalette;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import Advisee.LoginAndSignUp.Utils.Formatfield.FY_FormatFieldV01;
import Advisee.LoginAndSignUp.Utils.Passwordfield.FY_PasswordFieldV01;
import Advisee.LoginAndSignUp.Utils.Textfield.FY_TextFieldV01;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import net.miginfocom.swing.MigLayout;


// 3. Danışan kayıt Paneli
public class FY_PanelRegisterThird extends JPanel {
    
    public FY_TextFieldV01 txtEmail;
    public FY_FormatFieldV01 frmtTel;
    public FY_TextFieldV01 txtUsername;
    public FY_PasswordFieldV01 txtPassword;
    public FY_PasswordFieldV01 txtPasswordAgain;
    public FY_ButtonV01 btnSignUp;
    public FY_ButtonV01 btnPrev;
    
    private final Image arkaplanResmi;
    
    private final String dosyaYolu = "/Advisee/LoginAndSignUp";
    
    public FY_PanelRegisterThird(){
        setLayout(new MigLayout("wrap","push[center]push","160[]5[]5[]push[]5[bottom]60"));
        setBackground(new Color(255,255,255));
        initComponents();
        arkaplanResmi = new ImageIcon(getClass().getResource(this.dosyaYolu+"/Image/fy_logo_signup.png")).getImage();
    }
    
    // 3. Danışan kayıt paneli nesnelerinin oluşturulması
    private void initComponents() {
        
        txtEmail = new FY_TextFieldV01();
        txtEmail.setSuffixIcon(new ImageIcon(getClass().getResource(this.dosyaYolu+"/Icon/fy_email.png")));
        txtEmail.setHint("Email");
        
        try {
            MaskFormatter maskFormatter = new MaskFormatter("05##-###-####");
            maskFormatter.setPlaceholderCharacter('_');
            DefaultFormatterFactory formatterFactory = new DefaultFormatterFactory(maskFormatter);
            
            frmtTel = new FY_FormatFieldV01();
            frmtTel.setSuffixIcon(new ImageIcon(getClass().getResource(this.dosyaYolu+"/Icon/fy_telephone.png")));
            frmtTel.setFormatterFactory(formatterFactory);
            
        } catch (ParseException ex) {
            Logger.getLogger(FY_PanelRegisterFirst.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        txtUsername = new FY_TextFieldV01();
        txtUsername.setSuffixIcon(new ImageIcon(getClass().getResource(this.dosyaYolu+"/Icon/fy_username.png")));
        txtUsername.setHint("Kullanıcı Adı");
        
        txtPassword = new FY_PasswordFieldV01();
        txtPassword.setSuffixIcon(new ImageIcon(getClass().getResource(this.dosyaYolu+"/Icon/fy_password.png")));
        txtPassword.setHint("Şifre ");
        
        txtPasswordAgain = new FY_PasswordFieldV01();
        txtPasswordAgain.setSuffixIcon(new ImageIcon(getClass().getResource(this.dosyaYolu+"/Icon/fy_password.png")));
        txtPasswordAgain.setHint("Şifre Tekrar");
        
        
        btnSignUp = new FY_ButtonV01();
        btnSignUp.setBackground(ColorPalette.LightBlue);
        btnSignUp.setForeground(ColorPalette.White);
        btnSignUp.setText("Kayıt Ol");
        
        btnPrev = new FY_ButtonV01();
        btnPrev.setBackground(ColorPalette.LightBlue);
        btnPrev.setForeground(ColorPalette.White);
        btnPrev.setText("Geri Dön");
        
        addPanelItem();
    }
    
    // Oluşturulan panele nesnelerin eklenmesini sağlayan metod
    public void addPanelItem(){
        add(txtEmail,"w 35%, h 40, split 2");
        add(frmtTel, "w 35%, h 40");
        add(txtUsername,"w 71%");
        add(txtPassword,"w 35%, split 2");
        add(txtPasswordAgain,"w 35%");
        add(btnPrev,"w 35%, h 40, split 2");
        add(btnSignUp,"w 35%, h 40");

    }
    
    // Sayfadaki nesneleri temizleyen kod satırı
    public void clearObject(){
        this.txtEmail.setText(null);
        this.frmtTel.setText(null);
        this.txtUsername.setText(null);
        this.txtPassword.setText(null);
        this.txtPasswordAgain.setText(null);
    }
    
    // Sayfadaki verileri oluşturulan modele göre geri döndüren fonksiyon
    public AdviseeCreateThirdModel getData(){
        return new AdviseeCreateThirdModel(txtEmail.getText(), frmtTel.getText(), txtUsername.getText(), new String(txtPassword.getPassword()), new String(txtPasswordAgain.getPassword()));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(arkaplanResmi, 0, 0, getWidth(), getHeight(), this);
    }
}
