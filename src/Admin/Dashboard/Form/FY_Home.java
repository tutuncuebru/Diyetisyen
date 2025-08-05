package Admin.Dashboard.Form;

import Admin.Dashboard.Dialog.FY_Message;
import Admin.Dashboard.FY_Main;
import Admin.Dashboard.Model.FY_ModelCard;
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

    }
  private void initCardData() {
       // card1 için icon
        String iconPath4= "/Admin/Dashboard/Icon/fy_totalDanisan.png"; 
        Icon icon4 = new ImageIcon(getClass().getResource(iconPath4));
        card4.setData(new FY_ModelCard("Toplam Tarif", 53,icon4)); 
        card4.setShadowSize(15);
        card4.setShadowOpacity(0.4f);
        card4.setShadowColor(Color.BLACK);
        
        String iconPath1 = "/Admin/Dashboard/Icon/fy_totalDanisan.png"; 
        Icon icon1 = new ImageIcon(getClass().getResource(iconPath1));
        card1.setData(new FY_ModelCard("Toplam Danışan", 55,icon1));
        card1.setShadowSize(15);
        card1.setShadowOpacity(0.4f);
        card1.setShadowColor(Color.BLACK);
        
        String iconPath2 = "/Admin/Dashboard/Icon/fy_seanslar.png"; 
        Icon icon2 = new ImageIcon(getClass().getResource(iconPath2));
        card2.setData(new FY_ModelCard("Toplam Diyetisyen", 34,icon2));  
         card2.setShadowSize(15);
        card2.setShadowOpacity(0.4f);
        card2.setShadowColor(Color.BLACK);


        String iconPath3= "/Admin/Dashboard/Icon/fy_bosRandevular.png"; 
        Icon icon3 = new ImageIcon(getClass().getResource(iconPath3));
        card3.setData(new FY_ModelCard("Toplam Seans", 99,icon3));
        card3.setShadowSize(15);
        card3.setShadowOpacity(0.4f);
        card3.setShadowColor(Color.BLACK);
        
         
    }

    private boolean showMessage(String message) {
        FY_Message obj = new FY_Message(FY_Main.getFrames()[0], true);
        obj.showMessage(message);
        return obj.isOk();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        card1 = new Admin.Dashboard.Component.FY_Card();
        card2 = new Admin.Dashboard.Component.FY_Card();
        card3 = new Admin.Dashboard.Component.FY_Card();
        card4 = new Admin.Dashboard.Component.FY_Card();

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(417, Short.MAX_VALUE)
                .addComponent(card1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(90, 90, 90))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(158, 158, 158)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(card3, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(card4, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(282, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void card4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_card4MouseClicked
        System.out.println("Tıklandı!");
    }//GEN-LAST:event_card4MouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Admin.Dashboard.Component.FY_Card card1;
    private Admin.Dashboard.Component.FY_Card card2;
    private Admin.Dashboard.Component.FY_Card card3;
    private Admin.Dashboard.Component.FY_Card card4;
    // End of variables declaration//GEN-END:variables
}
