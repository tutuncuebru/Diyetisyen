package Advisee.LoginAndSignUp.Component;

import Advisee.Models.AdviseeCreateFirstModel;
import Utils.ColorPalette;
import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserV01;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import Advisee.LoginAndSignUp.Utils.Combobox.Cbv01.FY_ComboBoxV01;
import Advisee.LoginAndSignUp.Utils.Formatfield.FY_FormatFieldV01;
import Advisee.LoginAndSignUp.Utils.Textfield.FY_TextFieldV01;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;
import javax.swing.text.DefaultFormatterFactory;
import java.text.DecimalFormat;
import javax.swing.text.NumberFormatter;


// 1. Danışan kayıt Paneli
public class FY_PanelRegisterFirst extends JPanel {
  
    public FY_ButtonV01 btnContinue;
    public FY_TextFieldV01 txtName;
    public FY_TextFieldV01 txtSurname;
    public FY_TextFieldV01 txtDate;
    public FY_FormatFieldV01 frmtHeight;
    public FY_FormatFieldV01 frmtWeight;
    public FY_ComboBoxV01 cbGender;
    private FY_DateChooserV01 chDate;
    private final String IFilePath = "/Advisee/LoginAndSignUp";
    
    private final Image backgroundImage;

    public FY_PanelRegisterFirst(){
        setLayout(new MigLayout("wrap","push[center]push","160[]5[][]5[]push[bottom]60"));
        setBackground(ColorPalette.White);
        initComponents();
        this.txtDate.setText(null);
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_logo_signup.png")).getImage();
    }
    
    // 1. Danışan kayıt paneli nesnelerinin oluşturulması
    private void initComponents() {
       
        txtName = new FY_TextFieldV01();
        txtName.setHint("Ad");
        
        txtSurname = new FY_TextFieldV01();
        txtSurname.setHint("Soyad");
        
        cbGender = new FY_ComboBoxV01();
        cbGender.setEditable(false);
        cbGender.setModel(new DefaultComboBoxModel(new String[]{"Cinsiyet", "Erkek", "Kadın"}));
        
        txtDate = new FY_TextFieldV01();
        txtDate.setSuffixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_birthday-date.png")));
        txtDate.setHint("Doğum Tarihi");
        
        chDate = new FY_DateChooserV01();
        
        chDate.setTextField(txtDate);
        
        frmtHeight = new FY_FormatFieldV01();
        frmtHeight.setHint("Boy(cm)");
        frmtHeight.setSuffixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_height.png")));
        frmtHeight.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("##0.0"))));
        
        frmtWeight = new FY_FormatFieldV01();
        frmtWeight.setHint("Kilo");
        frmtWeight.setSuffixIcon(new ImageIcon(getClass().getResource(this.IFilePath+"/Icon/fy_weight.png")));
        frmtWeight.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("##0.0"))));
        
        btnContinue = new FY_ButtonV01();
        btnContinue.setBackground(ColorPalette.LightBlue);
        btnContinue.setForeground(ColorPalette.White);
        btnContinue.setText("Devam Et");
        
        addPanelItem();
    }
    
    // Oluşturulan panele nesnelerin eklenmesini sağlayan metod
    private void addPanelItem(){
        add(txtName,"w 71%, h 40");
        add(txtSurname,"w 71%, h 40");
        add(cbGender,"w 35%, h 40, split 2");
        add(txtDate,"w 35% , h 40");
        add(frmtHeight, "w 35%, h 40, split 2");
        add(frmtWeight, "w 35%, h 40");
        add(btnContinue,"w 71%, h 40");
    }
    
    // Sayfadaki verileri oluşturulan modele göre geri döndüren fonksiyon
    public AdviseeCreateFirstModel getData(){
        return new AdviseeCreateFirstModel(txtName.getText(), txtSurname.getText(), txtDate.getText(), cbGender.getSelectedItem().toString(), frmtHeight.getText(), frmtWeight.getText());
    }
    
    // Sayfadaki nesneleri temizleyen kod satırı
    public void clearObject(){
        this.txtName.setText(null);
        this.txtSurname.setText(null);
        this.frmtHeight.setText(null);
        this.frmtWeight.setText(null);
        this.txtDate.setText(null);
        this.cbGender.setSelectedIndex(0);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
