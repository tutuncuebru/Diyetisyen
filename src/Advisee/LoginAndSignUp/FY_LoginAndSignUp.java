package Advisee.LoginAndSignUp;

import Advisee.Models.AdviseeCreateFirstModel;
import Advisee.Models.AdviseeCreateModel;
import Advisee.Models.AdviseeCreateSecondModel;
import Advisee.Models.AdviseeCreateThirdModel;
import Database.Services.AllergyService;
import Database.Services.AdviseeService;
import Database.Services.DietitianService;
import Database.Services.DiseaseService;
import com.formdev.flatlaf.FlatLightLaf;
import Advisee.Dashboard.FY_danisan_Main;
import Advisee.LoginAndSignUp.Component.FY_PanelLeft;
import Advisee.LoginAndSignUp.Component.FY_PanelRight;
import Main.FY_menu_Main;
import Advisee.Models.AdviseeLoginModel;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import Advisee.Validations.AdviseeCreateFirstValidation;
import Advisee.Validations.AdviseeCreateSecondValidation;
import Advisee.Validations.AdviseeCreateThirdValidation;
import Advisee.Validations.AdviseeLoginValidation;

public class FY_LoginAndSignUp extends javax.swing.JFrame {
    private MigLayout layout;
    
    private FY_PanelLeft panelLeft;
    private FY_PanelRight panelRight;
    
    private AdviseeService adviseeService;
    private DietitianService dietitianService;
    private DiseaseService diseaseService;
    private AllergyService allergyService;
    
    private boolean isLoginAndRegister = true;
    private boolean isRegisterFirstAndSecond = false;
    private boolean isRegisterSecondAndThird = false;
    
    private final double panelLeftWidth = 50;
    private final double panelRightWidth = 50;
    
    private Animator animatorLeftRight;
    
    private AdviseeCreateFirstModel advicAdviseeCreateFirstModel = null;
    private AdviseeCreateSecondModel adviseeCreateSecondModel = null;
    private AdviseeCreateThirdModel adviseeCreateThirdModel = null;
    private AdviseeLoginModel adviseeLoginModel = null;
    
    private final DecimalFormat decimalFormat = new DecimalFormat("##0.###", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
    
    private final String IFilePath = "/Advisee/LoginAndSignUp";
    
    public FY_LoginAndSignUp() {
        initComponents();
        init();
        initService();
        Seticon();
    }
    
    // Servisleri başlattığımız metot
    private void initService(){
        adviseeService = new AdviseeService();
        dietitianService = new DietitianService();
        diseaseService = new DiseaseService();
        allergyService = new AllergyService();
    }

    
    // Oluşturulmuş olan 2 yardımcı panelin tek bir panelde birleştirildiği metot
    private void init() {
        layout = new MigLayout("fill, insets 0");
        
        panelLeft = new FY_PanelLeft();
        panelRight = new FY_PanelRight();
        
        createTimingTarget();
        setupAnimator();
        
        main.setLayout(layout);
        main.add(panelLeft, "width " + panelLeftWidth + "%, pos 1al 0 n 100%");
        main.add(panelRight,"width " + panelRightWidth + "%, pos 0al 0 n 100%");
        main.setComponentZOrder(panelLeft, 0);
        
        setupEventListeners();
    }
    
    private TimingTarget createTimingTarget() {
        return new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                updateLeftRightComp(fraction);
            }

            @Override
            public void end() {
                toggleLeftRightComp();
            }
        };
    }

    private void setupAnimator() {
        TimingTarget targetLeftRight = createTimingTarget();

        animatorLeftRight = new Animator(700, targetLeftRight);
        animatorLeftRight.setAcceleration(0.5f);
        animatorLeftRight.setDeceleration(0.5f);
        animatorLeftRight.setResolution(0);
    }
    
    private void updateLeftRightComp(float fraction) {
        double fractionLeft = isLoginAndRegister ? 1f - fraction : fraction;
        double fractionRight = isLoginAndRegister ? fraction : 1f - fraction;
        if (fraction >= 0.5f) {
            panelRight.showLoginAndRegister(isLoginAndRegister);
            setTitle(isLoginAndRegister ? "FİTYOLCULUK - KAYIT OL" : "FİTYOLCULUK - GİRİŞ YAP" );
            panelLeft.backgroundImage = new ImageIcon(getClass().getResource((isLoginAndRegister)? this.IFilePath+"/Image/fy_logo_left.png": this.IFilePath+"/Image/fy_logo_right.png")).getImage();
            panelLeft.btnChangePanel.setText(isLoginAndRegister ? "Hesabım var!": "Henüz bir hesabım yok!");
        }

        fractionLeft = Double.parseDouble(decimalFormat.format(fractionLeft));
        fractionRight = Double.parseDouble(decimalFormat.format(fractionRight));

        layout.setComponentConstraints(panelLeft, "width " + panelLeftWidth + "%, pos" + fractionLeft + "al 0 n 100%");
        layout.setComponentConstraints(panelRight, "width " + panelRightWidth + "%, pos" + fractionRight + "al 0 n 100%");
        main.revalidate();
    }
    
    private void toggleLeftRightComp() {
        isLoginAndRegister = !isLoginAndRegister;
        isRegisterFirstAndSecond = false;
        isRegisterSecondAndThird = false;
    }
    
    // Paneller üzerinde gerçekleşen eventlerle ilgili işlemlerin yapıldığı metot
    private void setupEventListeners(){
        
        // Panel Left sınıfı üzerinde yapılan tetiklemelere karşılık gelen kod satırı -> Örneğin, btnHome butonuna basıldığında anasayfaya dönülmesini sağlar.
        panelLeft.addEvent((ActionEvent ae) -> {
            if (ae.getSource() == panelLeft.btnChangePanel) {
                if (!animatorLeftRight.isRunning()) {
                   animatorLeftRight.start();
                }
            }else if(ae.getSource() == panelLeft.btnHome){
                handleHome();
            }
        });
        
        
       // Panel Right sınıfı üzerinde yapılan tetiklemelere karşılık gelen kod satırı -> Örneğin, btnLogin butonuna basıldığında gerekli kontrollerinin yapılıp dashboard kısmına yönlendirmesi.
       panelRight.addEvent((ActionEvent ae) -> {
            if (ae.getSource() == panelRight.panelLogin.btnLogin) {
                adviseeLoginModel = panelRight.panelLogin.getData();
                handleLogin(adviseeLoginModel);
            }else if (ae.getSource() == panelRight.panelRegisterFirst.btnContinue) {
                advicAdviseeCreateFirstModel = panelRight.panelRegisterFirst.getData();
                handleRegisterFirst(advicAdviseeCreateFirstModel);
            } else if (ae.getSource() == panelRight.panelRegisterSecond.btnPrev) {
                handleRegisterSecondPrev();
            } else if (ae.getSource() == panelRight.panelRegisterSecond.btnContinue) {
                adviseeCreateSecondModel = panelRight.panelRegisterSecond.getData();
                handleRegisterSecond(adviseeCreateSecondModel);
            } else if (ae.getSource() == panelRight.panelRegisterThird.btnPrev) {
                handleRegisterThirdPrev();
            } else if (ae.getSource() == panelRight.panelRegisterThird.btnSignUp) {
                adviseeCreateThirdModel = panelRight.panelRegisterThird.getData();
                AdviseeCreateModel adviseeCreateModel = new AdviseeCreateModel(advicAdviseeCreateFirstModel, adviseeCreateSecondModel, adviseeCreateThirdModel);
                handleRegisterThird(adviseeCreateThirdModel, adviseeCreateModel);
            }
        });
    }

    // BtnHome buttonuna basıldığında çalışan metot
    private void handleHome(){
        FY_menu_Main kullaniciGirisForm = new FY_menu_Main();
        kullaniciGirisForm.setVisible(true);

        JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panelLeft.btnHome);
        currentFrame.dispose();
    }
    
    // BtnLogin buttonuna basıldığında çalışan metot
    private void handleLogin(AdviseeLoginModel adviseeLoginModel) {
        AdviseeLoginValidation adviseeLoginValidation = new AdviseeLoginValidation(adviseeLoginModel);
        String error = adviseeLoginValidation.Error();

        if(error != null){
            JOptionPane.showMessageDialog(null, error,"Kullanıcı Girişi",JOptionPane.ERROR_MESSAGE);
        }else{
            if (this.adviseeService.loginAdvisee(adviseeLoginModel.username, adviseeLoginModel.password)) {
                JOptionPane.showMessageDialog(null, "Başarılı bir şekilde giriş yapıldı.", "Kullanıcı Girişi", JOptionPane.INFORMATION_MESSAGE);
                // id`yi danisan sayfasina yonlendirme
                int id = this.adviseeService.getIdByUsername(adviseeLoginModel.username);
                FY_danisan_Main fY_danisan_Main = new FY_danisan_Main(id);
                fY_danisan_Main.setVisible(true);
                JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(panelRight.panelLogin.btnLogin);
                currentFrame.dispose();
            }else{
                JOptionPane.showMessageDialog(null, "Kullanici adi veya şifresi hatalı!","Kullanıcı Girişi",JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // BtnRegister buttonuna basıldığında çalışan metot
    private void handleRegister(AdviseeCreateModel adviseeCreateModel){
        try {
            if (this.adviseeService.addAdvisee(adviseeCreateModel)) {
                String[] name_surname = adviseeCreateModel.adviseeCreateSecondModel.Dietitian.split("\\s+");
                int dietitian_id = this.dietitianService.getIdByDietitianNameAndSurname(name_surname[0],name_surname[1]);
                int user_id = this.adviseeService.getIdByUsername(adviseeCreateModel.adviseeCreateThirdModel.Username);
                this.dietitianService.addDietitianAdvisee(dietitian_id, user_id);
                if (adviseeCreateModel.adviseeCreateSecondModel.Diseases != null)
                    this.adviseeService.addDisease(this.diseaseService.getIdListByNameList(adviseeCreateModel.adviseeCreateSecondModel.Diseases), user_id);
                
                if (adviseeCreateModel.adviseeCreateSecondModel.Allergies != null)
                    this.adviseeService.addAlerji(this.allergyService.getIdByAlerjiName(this.adviseeCreateSecondModel.Allergies), user_id);
                JOptionPane.showMessageDialog(null, "Başarıyla kayıt olundu.!","Kullanıcı Kayıt",JOptionPane.INFORMATION_MESSAGE);
            }else{
                JOptionPane.showMessageDialog(null, "Kayıt olurken bir hata ile karşılaşıldı.","Kullanıcı Kayıt!",JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   // registerFirst panelinde bulunan btnContinue buttonuna basıldığında çalışan metot
   private void handleRegisterFirst(AdviseeCreateFirstModel adviseeCreateFirstModel) {
        AdviseeCreateFirstValidation adviseeCreateFirstValidation = new AdviseeCreateFirstValidation(adviseeCreateFirstModel);
        String error = adviseeCreateFirstValidation.Error();
        
        if (error != null) {
            JOptionPane.showMessageDialog(JOptionPane.getRootFrame(), error, "Danışan Kayıt!", JOptionPane.ERROR_MESSAGE);
        } else {
            panelRight.showRegisterFirstAndSecond(isRegisterFirstAndSecond);
            isRegisterFirstAndSecond = !isRegisterFirstAndSecond;
        }
    }
   
    // registerSecond panelinde bulunan btnContinue buttonuna basıldığında çalışan metot
    private void handleRegisterSecond(AdviseeCreateSecondModel adviseeCreateSecondModel) {
        AdviseeCreateSecondValidation adviseeCreateSecondValidation = new AdviseeCreateSecondValidation(adviseeCreateSecondModel);
        String error = adviseeCreateSecondValidation.Error();
        if (error != null) {
            JOptionPane.showMessageDialog(JOptionPane.getRootFrame(), error, "Danışan Kayıt!", JOptionPane.ERROR_MESSAGE);
        } else {
            panelRight.showRegisterSecondAndThird(isRegisterSecondAndThird);
            isRegisterSecondAndThird = !isRegisterSecondAndThird;
        }
    }
    
    // registerThird panelinde bulunan btnContinue buttonuna basıldığında çalışan metot
    private void handleRegisterThird(AdviseeCreateThirdModel adviseeCreateThirdModel, AdviseeCreateModel adviseeCreateModel) {
        AdviseeCreateThirdValidation adviseeCreateThirdValidation = new AdviseeCreateThirdValidation(adviseeCreateThirdModel);
        String error = adviseeCreateThirdValidation.Error();
        if (error != null) {
            JOptionPane.showMessageDialog(JOptionPane.getRootFrame(), error, "Danışan Kayıt!", JOptionPane.ERROR_MESSAGE);
        }else {
            handleRegister(adviseeCreateModel);
            animatorLeftRight.start();
            clearItem();
        }
    }
    
    // registerSecond panelinde bulunan btnPrev buttonuna basıldığında çalışan metot
    private void handleRegisterSecondPrev() {
        panelRight.showRegisterFirstAndSecond(isRegisterFirstAndSecond);
        isRegisterFirstAndSecond = !isRegisterFirstAndSecond;
    }

    // registerThird panelinde bulunan btnPrev buttonuna basıldığında çalışan metot
    private void handleRegisterThirdPrev() {
        panelRight.showRegisterSecondAndThird(isRegisterSecondAndThird);
        isRegisterSecondAndThird = !isRegisterSecondAndThird;
    }
    
    // Kayıt işleminden sonra nesnelerin toplu temizlenmesini sağlayan kod burada çağrılır. Bu, paneller üzerinde bulunan hazırladığımız metotları çağırır.
    public void clearItem(){
        this.panelRight.panelRegisterFirst.clearObject();
        this.panelRight.panelRegisterSecond.clearObject();
        this.panelRight.panelRegisterThird.clearObject();
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        main = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FİTYOLCULUK - GİRİŞ YAP");
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        main.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout mainLayout = new javax.swing.GroupLayout(main);
        main.setLayout(mainLayout);
        mainLayout.setHorizontalGroup(
            mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1000, Short.MAX_VALUE)
        );
        mainLayout.setVerticalGroup(
            mainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(main)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

        public static void main(String[] args) {
            try {
                UIManager.setLookAndFeel(new FlatLightLaf());
            } catch (UnsupportedLookAndFeelException e) {
                System.out.println(e);
            }
            
            java.awt.EventQueue.invokeLater(() -> {
                new FY_LoginAndSignUp().setVisible(true);
            });
        }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane main;
    // End of variables declaration//GEN-END:variables

    
    // Görev yöneticinde bulunan icon
    private void Seticon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource(this.IFilePath+"/Icon/fy_mini-logo.png")));
    }
}
