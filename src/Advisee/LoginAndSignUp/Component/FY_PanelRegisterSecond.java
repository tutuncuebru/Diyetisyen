package Advisee.LoginAndSignUp.Component;

import Advisee.Models.AdviseeCreateSecondModel;
import Dietitian.Models.DietitianAboutModel;
import Database.Services.AllergyService;
import Database.Services.DietitianService;
import Database.Services.DiseaseService;
import Utils.ColorPalette;
import com.formdev.flatlaf.FlatClientProperties;
import Advisee.LoginAndSignUp.Utils.Button.FY_ButtonV01;
import Advisee.LoginAndSignUp.Utils.Combobox.Cbv01.FY_ComboBoxV01;
import Advisee.LoginAndSignUp.Utils.Combobox.Cbv02.FY_ComboBoxV02;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import net.miginfocom.swing.MigLayout;

// 2. Danışan kayıt Paneli
public class FY_PanelRegisterSecond extends JPanel {
    
    public FY_ButtonV01 btnContinue;
    public FY_ButtonV01 btnPrev;
    public FY_ComboBoxV01 cbActivity;
    public FY_ComboBoxV01 cbDietitian;
    public FY_ComboBoxV02 cbDiseases;
    public FY_ComboBoxV02 cbAllergies;
    private JLabel lblAllergy;
    private JLabel lblDisease;
    private final Image backgroundImage;
    
    private AllergyService allergyService;
    private DietitianService dietitianService;
    private DiseaseService diseaseService;
    
    private final String IFilePath = "/Advisee/LoginAndSignUp";
    
    public FY_PanelRegisterSecond(){
        initService();
        setLayout(new MigLayout("wrap","push[center]push","160[]1[]1[]1[]5[]5[]push[]5[bottom]60"));
        setBackground(new Color(255,255,255));
        initComponents();
        backgroundImage = new ImageIcon(getClass().getResource(this.IFilePath+"/Image/fy_logo_signup.png")).getImage();
    }
    
    // Servisleri başlattığımız metot
    private void initService(){
        this.allergyService = new AllergyService();
        this.dietitianService = new DietitianService();
        this.diseaseService = new DiseaseService();
    }
    
    // Alerji bilgilerinin servis aracılığıyla çekilip string diziye atanıp tekrar döndürülmesini sağlayan kod
    private String[] handleAllergies(){
        ArrayList<String> AllergyNameList = this.allergyService.getAllNameAllergy();
        String[] resultArray = new String[AllergyNameList.size()];
        resultArray = AllergyNameList.toArray(resultArray);
        return resultArray;
    }
    
    // Hastalık bilgilerinin servis aracılığıyla çekilip string diziye atanıp tekrar döndürülmesini sağlayan kod
    private String[] handleDiseases(){
        ArrayList<String> allNameList = this.diseaseService.getAllNameDiease();
        String[] resultArray = new String[allNameList.size()];
        resultArray = allNameList.toArray(resultArray);
        return resultArray;
    }
    
    // Diyetisyen bilgilerinin servis aracılığıyla çekilip string diziye atanıp tekrar döndürülmesini sağlayan kod
    private String[] handleDietitian() {
        ArrayList<String> DietitianNameAndSurnameList = new ArrayList<>();
        DietitianNameAndSurnameList.add("Diyetisyenler");
        for (DietitianAboutModel item : this.dietitianService.getAllAboutModelDiyetisyen()) {
            DietitianNameAndSurnameList.add(item.Name + " " + item.Surname);
        }
        String[] result = new String[DietitianNameAndSurnameList.size()];
        result = DietitianNameAndSurnameList.toArray(result);
        return result;
    }

    // 2.  Danışan kayıt paneli nesnelerinin oluşturulması
    private void initComponents() {
        lblDisease = new JLabel("Hastalık");
        lblDisease.setForeground(ColorPalette.DarkGreen);
        
        cbDiseases = new FY_ComboBoxV02();
        cbDiseases.putClientProperty(FlatClientProperties.STYLE, ""
                + "buttonEditableBackground: #93caebd9;"
                + "buttonFocusedBackground: #93caebd9;"
                + "background: #93caebd9");
        cbDiseases.setModel(new javax.swing.DefaultComboBoxModel<>(handleDiseases()));
        
        lblAllergy = new JLabel("Alerjiler");
        
        cbAllergies = new FY_ComboBoxV02();
        cbAllergies.putClientProperty(FlatClientProperties.STYLE, ""
                + "buttonEditableBackground: #93caebd9;"
                + "buttonFocusedBackground: #93caebd9;"
                + "background: #93caebd9");
        cbAllergies.setModel(new javax.swing.DefaultComboBoxModel<>(handleAllergies()));

        cbDietitian = new FY_ComboBoxV01();
        cbDietitian.setModel(new DefaultComboBoxModel(handleDietitian()));
        
        cbActivity = new FY_ComboBoxV01();
        cbActivity.setEditable(false);
        cbActivity.setModel(new DefaultComboBoxModel(new String[]{"Günlük Aktivite", "Hiç yapmıyorum", "Az yapıyorum","Orta düzeyde yapıyorum","Fazla yapıyorum","Çok fazla yapıyorum"}));
       
        btnContinue = new FY_ButtonV01();
        btnContinue.setBackground(ColorPalette.LightBlue);
        btnContinue.setForeground(ColorPalette.White);
        btnContinue.setText("Devam Et");
        
        btnPrev = new FY_ButtonV01();
        btnPrev.setBackground(ColorPalette.LightBlue);
        btnPrev.setForeground(ColorPalette.White);
        btnPrev.setText("Geri Dön");
        
        addPanelItem();
    }
    
    // Oluşturulan panele nesnelerin eklenmesini sağlayan metod
    public void addPanelItem(){
        add(lblDisease  ,"w 71%, h 20");
        add(cbDiseases, "w 71%, h 40");
        add(lblAllergy, "w 71%, h 20");
        add(cbAllergies,"w 71%, h 40");
        add(cbActivity,"w 71%, h 40");
        add(cbDietitian,"w 71%, h 40");
        add(btnPrev,"w 35%, h 40, split 2");
        add(btnContinue,"w 35%, h 40");
    }
    
    // Sayfadaki verileri oluşturulan modele göre geri döndüren fonksiyon
    public AdviseeCreateSecondModel getData(){
        return new AdviseeCreateSecondModel(cbDiseases.getSelectedItems(), cbAllergies.getSelectedItems(),String.valueOf(cbActivity.getSelectedIndex()), cbDietitian.getSelectedItem().toString());
    }
    
    // Sayfadaki nesneleri temizleyen kod satırı
    public void clearObject(){
        this.cbAllergies.clearSelectedItems();
        this.cbActivity.setSelectedIndex(0);
        this.cbDietitian.setSelectedIndex(0);
        this.cbDiseases.clearSelectedItems();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
