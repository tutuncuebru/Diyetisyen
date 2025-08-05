package Dietitian.Dashboard;

import Dietitian.Dashboard.Component.FY_Header;
import Dietitian.Dashboard.Component.FY_Menu;
import Dietitian.Dashboard.Form.FY_danisanListesi;
import Dietitian.Dashboard.Form.FY_Kahvalti;
import Dietitian.Dashboard.Form.FY_Oglen;
import Dietitian.Dashboard.Form.FY_Aksam;
import Dietitian.Dashboard.Form.FY_araOgun;
import Dietitian.Dashboard.Form.FY_RandevuList;
import Dietitian.Dashboard.Form.FY_RandevuEkle;
import Dietitian.Dashboard.Form.FY_diyetOlustur;
import Dietitian.Dashboard.Form.FY_mevcutDiyet;
import Dietitian.Dashboard.Form.FY_Home;
import Dietitian.Dashboard.Form.MainForm;
import Dietitian.Dashboard.Swing.FY_MenuItem;
import Dietitian.Dashboard.Swing.PopupMenu;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import Dietitian.Dashboard.Event.FY_EventMenuSelected;
import Dietitian.Dashboard.Event.FY_EventShowPopupMenu;

public class FY_diyetsiyen_giris_Main extends javax.swing.JFrame {

    private MigLayout layout;
    private FY_Menu menu;
    private FY_Header header;
    private MainForm main;
    private Animator animator;

    public FY_diyetsiyen_giris_Main() {
        initComponents();
        init();
    }
    
    public FY_diyetsiyen_giris_Main(int dietitian_id) {
        initComponents();
        init();
        System.out.println(dietitian_id);
    }

    private void init() {
        layout = new MigLayout("fill", "0[]0[100%, fill]0", "0[fill, top]0");
        bg.setLayout(layout);
        menu = new FY_Menu();
        header = new FY_Header();
        main = new MainForm();
        menu.addEvent(new FY_EventMenuSelected() {
            @Override
            public void menuSelected(int menuIndex, int subMenuIndex) {
                System.out.println("Menu Index : " + menuIndex + " SubMenu Index " + subMenuIndex);
                if (menuIndex == 0)
                {
                    main.showForm(new FY_Home());
                }
                else if(menuIndex==1)
                {
                       main.showForm(new FY_danisanListesi());
                }
                else if(menuIndex==2)
                {
                     if(subMenuIndex==0)
                {
                    main.showForm(new FY_Kahvalti());
                }
                  else if(subMenuIndex==1)
                {
                   main.showForm(new FY_Oglen());
                }
                         else if(subMenuIndex==2)
                {
                   main.showForm(new FY_Aksam());
                }
                                else if(subMenuIndex==3)
                {
                   main.showForm(new FY_araOgun());
                }
                }
                
                
                 else if(menuIndex==3)
                {
                
                  if(subMenuIndex==0)
                {
                    main.showForm(new FY_RandevuList());
                }
                  else if(subMenuIndex==1)
                {
                   main.showForm(new FY_RandevuEkle());
                }
                  
                }
               
            
            
           else if(menuIndex==4)
{
    if(subMenuIndex==0)
    {
        main.showForm(new FY_diyetOlustur());
    }
    else if(subMenuIndex==1)
    {
        main.showForm(new FY_mevcutDiyet());
    }

}
            }
            

            
        });
        menu.addEventShowPopup(new FY_EventShowPopupMenu() {
            @Override
            public void showPopup(Component com) {
                FY_MenuItem item = (FY_MenuItem) com;
                PopupMenu popup = new PopupMenu(FY_diyetsiyen_giris_Main.this, item.getIndex(), item.getEventSelected(), item.getMenu().getSubMenu());
                int x = FY_diyetsiyen_giris_Main.this.getX() + 52;
                int y = FY_diyetsiyen_giris_Main.this.getY() + com.getY() + 86;
                popup.setLocation(x, y);
                popup.setVisible(true);
            }
        });
        menu.initMenuItem();
        bg.add(menu, "w 230!, spany 2");    // Span Y 2cell
        bg.add(header, "h 50!, wrap");
        bg.add(main, "w 100%, h 100%");
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                double width;
                if (menu.isShowMenu()) {
                    width = 60 + (170 * (1f - fraction));
                } else {
                    width = 60 + (170 * fraction);
                }
                layout.setComponentConstraints(menu, "w " + width + "!, spany2");
                menu.revalidate();
            }

            @Override
            public void end() {
                menu.setShowMenu(!menu.isShowMenu());
                menu.setEnableMenu(true);
            }

        };
        animator = new Animator(500, target);
        animator.setResolution(0);
        animator.setDeceleration(0.5f);
        animator.setAcceleration(0.5f);
        header.addMenuEvent(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                if (!animator.isRunning()) {
                    animator.start();
                }
                menu.setEnableMenu(false);
                if (menu.isShowMenu()) {
                    menu.hideallMenu();
                }
            }
        });
        main.showForm(new FY_Home());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JLayeredPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        bg.setBackground(new java.awt.Color(237, 229, 222));
        bg.setOpaque(true);

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1400, Short.MAX_VALUE)
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FY_diyetsiyen_giris_Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FY_diyetsiyen_giris_Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FY_diyetsiyen_giris_Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FY_diyetsiyen_giris_Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FY_diyetsiyen_giris_Main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLayeredPane bg;
    // End of variables declaration//GEN-END:variables
}
