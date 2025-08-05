package Dietitian.Dashboard.Form;

import Dietitian.Dashboard.Dialog.FY_Message;
import Dietitian.Dashboard.FY_diyetsiyen_giris_Main;
import Dietitian.Dashboard.Model.FY_ModelCard;
import Dietitian.Dashboard.Swing.Noticeboard.FY_ModelNoticeBoard;
import java.awt.Color;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class FY_Home extends javax.swing.JPanel {

    public FY_Home() {
        initComponents();
        setOpaque(false);
        initData();
    }

    private void initData() {
        initCardData();
        initNoticeBoard();
    }

  private void initCardData() {
      
        String iconPath1 = "/Dietitian/Dashboard/Icon/fy_totalDanisan.png"; 
        Icon icon1 = new ImageIcon(getClass().getResource(iconPath1));
        card1.setData(new FY_ModelCard("Toplam Danışan", 55,icon1));
        card1.setShadowSize(15);
        card1.setShadowOpacity(0.4f);
        card1.setShadowColor(Color.BLACK);
        
        String iconPath2 = "/Dietitian/Dashboard/Icon/fy_seanslar.png"; 
        Icon icon2 = new ImageIcon(getClass().getResource(iconPath2));
        card2.setData(new FY_ModelCard("    Seanslarım", 34,icon2));  
         card2.setShadowSize(15);
        card2.setShadowOpacity(0.4f);
        card2.setShadowColor(Color.BLACK);


        String iconPath3= "/Dietitian/Dashboard/Icon/fy_bosRandevular.png"; 
        Icon icon3 = new ImageIcon(getClass().getResource(iconPath3));
        card3.setData(new FY_ModelCard("  Boş Seanslarım", 99,icon3));
        card3.setShadowSize(15);
        card3.setShadowOpacity(0.4f);
        card3.setShadowColor(Color.BLACK);
        
          // card1 için icon
        String iconPath4= "/Dietitian/Dashboard/Icon/fy_basariliDanisan.png"; 
        Icon icon4 = new ImageIcon(getClass().getResource(iconPath4));
        card4.setData(new FY_ModelCard("Başarılı Danışan", 53,icon4)); 
        card4.setShadowSize(15);
        card4.setShadowOpacity(0.4f);
        card4.setShadowColor(Color.BLACK);
    }
private void initNoticeBoard() {
    noticeBoard.addDate("01/03/2024");

    noticeBoard.addNoticeBoard(new FY_ModelNoticeBoard(new Color(56, 111, 67), "Tunahan Şirin", " 09:00", "Çölyak diyetimde hedefime ulaşmama az kaldı \n"));
    noticeBoard.addNoticeBoard(new FY_ModelNoticeBoard(new Color(56, 111, 67), "Buse Keskin", " 11:00", "İlk gelişim olucak bibere karşı allerjim var \n"));
    noticeBoard.addNoticeBoard(new FY_ModelNoticeBoard(new Color(56, 111, 67), "Sudenaz Yazıcı", " 13:00", "Aralıklı Oruç diyeti yapıyorum ama başaramıyorum \n"));
    noticeBoard.addNoticeBoard(new FY_ModelNoticeBoard(new Color(56, 111, 67), "Eda Kiraz", " 15:00", "Ketojen Diyeti . \n"));
    noticeBoard.addNoticeBoard(new FY_ModelNoticeBoard(new Color(56, 111, 67), "Ebru Tütüncü", " 17:00", "Vegan Diyeti nasıl uygulanacagı hakkında bilgim yok\n"));

    noticeBoard.scrollToTop();
}



    private boolean showMessage(String message) {
        FY_Message obj = new FY_Message(FY_diyetsiyen_giris_Main.getFrames()[0], true);
        obj.showMessage(message);
        return obj.isOk();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        card1 = new Dietitian.Dashboard.Component.FY_Card();
        card2 = new Dietitian.Dashboard.Component.FY_Card();
        card3 = new Dietitian.Dashboard.Component.FY_Card();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        noticeBoard = new Dietitian.Dashboard.Swing.Noticeboard.FY_NoticeBoard();
        card4 = new Dietitian.Dashboard.Component.FY_Card();

        setBackground(new java.awt.Color(219, 219, 219));
        setPreferredSize(new java.awt.Dimension(1400, 700));

        card1.setBackground(new java.awt.Color(119, 187, 134));
        card1.setColorGradient(new java.awt.Color(119, 187, 134));
        card1.setPreferredSize(new java.awt.Dimension(250, 250));

        card2.setBackground(new java.awt.Color(119, 187, 134));
        card2.setColorGradient(new java.awt.Color(119, 187, 134));

        card3.setBackground(new java.awt.Color(102, 178, 118));
        card3.setColorGradient(new java.awt.Color(102, 178, 118));

        jPanel1.setBackground(new java.awt.Color(206, 228, 213));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(76, 76, 76));
        jLabel2.setText("Randevu - Bugün");
        jLabel2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));

        noticeBoard.setBackground(new java.awt.Color(206, 228, 213));
        noticeBoard.setForeground(new java.awt.Color(206, 228, 213));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2)
                .addContainerGap(194, Short.MAX_VALUE))
            .addComponent(noticeBoard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(noticeBoard, javax.swing.GroupLayout.DEFAULT_SIZE, 516, Short.MAX_VALUE))
        );

        card4.setBackground(new java.awt.Color(119, 187, 134));
        card4.setColorGradient(new java.awt.Color(119, 187, 134));
        card4.setPreferredSize(new java.awt.Dimension(250, 250));
        card4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                card4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(425, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(card1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(67, 67, 67)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(95, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void card4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_card4MouseClicked
        System.out.println("Tıklandı!");
    }//GEN-LAST:event_card4MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Dietitian.Dashboard.Component.FY_Card card1;
    private Dietitian.Dashboard.Component.FY_Card card2;
    private Dietitian.Dashboard.Component.FY_Card card3;
    private Dietitian.Dashboard.Component.FY_Card card4;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private Dietitian.Dashboard.Swing.Noticeboard.FY_NoticeBoard noticeBoard;
    // End of variables declaration//GEN-END:variables
}
