package Advisee.Dashboard.Form;

import Advisee.Dashboard.Dialog.FY_Message;
import Advisee.Dashboard.FY_danisan_Main;
import Advisee.Dashboard.Model.FY_ModelCard;
import java.awt.Color;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class FY_Home extends javax.swing.JPanel {

    private int MevcutKilo;
    private int HedefKilo;
    private int BaslangicKilo;
    private int KitleEndeksi;
    private int Karbonhidrat;
    private int Protein;
    private int Yag;
    private int GunlukKalori;

    public FY_Home() {
        initComponents();
        setOpaque(false);
        initCardData();
    }

    private void initCardData() {
        String iconPath1 = "/Advisee/Dashboard/Icon/fy_mevcut.png";
        Icon icon1 = new ImageIcon(getClass().getResource(iconPath1));
        card1.setData(new FY_ModelCard("Mevcut Kilo:", MevcutKilo, icon1));
        card1.setShadowSize(15);
        card1.setShadowOpacity(0.4f);
        card1.setShadowColor(Color.BLACK);

        String iconPath4 = "/Advisee/Dashboard/Icon/fy_hedef.png";
        Icon icon4 = new ImageIcon(getClass().getResource(iconPath4));
        card4.setData(new FY_ModelCard("Hedef Kilo:", HedefKilo, icon4));
        card4.setShadowSize(15);
        card4.setShadowOpacity(0.4f);
        card4.setShadowColor(Color.BLACK);

        String iconPath2 = "/Advisee/Dashboard/Icon/fy_baslangic.png";
        Icon icon2 = new ImageIcon(getClass().getResource(iconPath2));
        card2.setData(new FY_ModelCard("Başlangıç Kilo:", BaslangicKilo, icon2));
        card2.setShadowSize(15);
        card2.setShadowOpacity(0.4f);
        card2.setShadowColor(Color.BLACK);

        String iconPath3 = "/Advisee/Dashboard/Icon/fy_bmi.png";
        Icon icon3 = new ImageIcon(getClass().getResource(iconPath3));
        card3.setData(new FY_ModelCard("Vücut Kitle Endeksi:", KitleEndeksi, icon3));
        card3.setShadowSize(15);
        card3.setShadowOpacity(0.4f);
        card3.setShadowColor(Color.BLACK);

        String iconPath5 = "/Advisee/Dashboard/Icon/fy_karbonhidrat.png";
        Icon icon5 = new ImageIcon(getClass().getResource(iconPath5));
        card5.setData(new FY_ModelCard("Günlük Karbonhidrat:", Karbonhidrat, icon5));
        card5.setShadowSize(15);
        card5.setShadowOpacity(0.4f);
        card5.setShadowColor(Color.BLACK);

        String iconPath6 = "/Advisee/Dashboard/Icon/fy_protein.png";
        Icon icon6 = new ImageIcon(getClass().getResource(iconPath6));
        card6.setData(new FY_ModelCard("Günlük Protein:", Protein, icon6));
        card6.setShadowSize(15);
        card6.setShadowOpacity(0.4f);
        card6.setShadowColor(Color.BLACK);

        String iconPath7 = "/Advisee/Dashboard/Icon/fy_yag.png";
        Icon icon7 = new ImageIcon(getClass().getResource(iconPath7));
        card7.setData(new FY_ModelCard("Günlük Yağ:", Yag, icon7));
        card7.setShadowSize(15);
        card7.setShadowOpacity(0.4f);
        card7.setShadowColor(Color.BLACK);

        String iconPath8 = "/Advisee/Dashboard/Icon/fy_kalori.png";
        Icon icon8 = new ImageIcon(getClass().getResource(iconPath8));
        card8.setData(new FY_ModelCard("Günlük Kalori:", GunlukKalori, icon8));
        card8.setShadowSize(15);
        card8.setShadowOpacity(0.4f);
        card8.setShadowColor(Color.BLACK);
    }

    private boolean showMessage(String message) {
        FY_Message obj = new FY_Message(FY_danisan_Main.getFrames()[0], true);
        obj.showMessage(message);
        return obj.isOk();
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        card1 = new Advisee.Dashboard.Component.FY_Card();
        card2 = new Advisee.Dashboard.Component.FY_Card();
        card3 = new Advisee.Dashboard.Component.FY_Card();
        card4 = new Advisee.Dashboard.Component.FY_Card();
        card5 = new Advisee.Dashboard.Component.FY_Card();
        card6 = new Advisee.Dashboard.Component.FY_Card();
        card7 = new Advisee.Dashboard.Component.FY_Card();
        card8 = new Advisee.Dashboard.Component.FY_Card();

        setBackground(new java.awt.Color(219, 219, 219));
        setPreferredSize(new java.awt.Dimension(1400, 700));

        card1.setBackground(new java.awt.Color(119, 187, 134));
        card1.setColorGradient(new java.awt.Color(119, 187, 134));
        card1.setPreferredSize(new java.awt.Dimension(250, 250));

        card2.setBackground(new java.awt.Color(119, 187, 134));
        card2.setColorGradient(new java.awt.Color(119, 187, 134));

        card3.setBackground(new java.awt.Color(119, 187, 134));
        card3.setColorGradient(new java.awt.Color(119, 187, 134));

        card4.setBackground(new java.awt.Color(119, 187, 134));
        card4.setColorGradient(new java.awt.Color(119, 187, 134));
        card4.setPreferredSize(new java.awt.Dimension(250, 250));
        card4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                card4MouseClicked(evt);
            }
        });

        card5.setBackground(new java.awt.Color(119, 187, 134));
        card5.setColorGradient(new java.awt.Color(119, 187, 134));
        card5.setPreferredSize(new java.awt.Dimension(250, 250));

        card6.setBackground(new java.awt.Color(119, 187, 134));
        card6.setColorGradient(new java.awt.Color(119, 187, 134));
        card6.setPreferredSize(new java.awt.Dimension(250, 250));

        card7.setBackground(new java.awt.Color(119, 187, 134));
        card7.setColorGradient(new java.awt.Color(119, 187, 134));
        card7.setPreferredSize(new java.awt.Dimension(250, 250));

        card8.setBackground(new java.awt.Color(119, 187, 134));
        card8.setColorGradient(new java.awt.Color(119, 187, 134));
        card8.setPreferredSize(new java.awt.Dimension(250, 250));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(313, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(card1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3))
                    .addComponent(card5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3))
                    .addComponent(card6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3))
                    .addComponent(card7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(104, 104, 104))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card5, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card8, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(card6, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(card7, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(112, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
 
    private void card4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_card4MouseClicked
       
    }//GEN-LAST:event_card4MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Advisee.Dashboard.Component.FY_Card card1;
    private Advisee.Dashboard.Component.FY_Card card2;
    private Advisee.Dashboard.Component.FY_Card card3;
    private Advisee.Dashboard.Component.FY_Card card4;
    private Advisee.Dashboard.Component.FY_Card card5;
    private Advisee.Dashboard.Component.FY_Card card6;
    private Advisee.Dashboard.Component.FY_Card card7;
    private Advisee.Dashboard.Component.FY_Card card8;
    // End of variables declaration//GEN-END:variables
}
