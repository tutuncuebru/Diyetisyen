package Dietitian.Dashboard.Component;

import java.awt.event.ActionListener;

public class FY_Header extends javax.swing.JPanel {

    public FY_Header() {
        initComponents();
    }

    public void addMenuEvent(ActionListener event) {
        cmdMenu.addActionListener(event);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmdMenu = new Dietitian.Dashboard.Swing.FY_Button();
        pic = new Dietitian.Dashboard.Swing.FY_ImageAvatar();
        lbUserName = new javax.swing.JLabel();
        lbRole = new javax.swing.JLabel();

        setBackground(new java.awt.Color(153, 204, 164));

        cmdMenu.setBackground(new java.awt.Color(153, 204, 164));
        cmdMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_ucCizgi.png")));

        pic.setBackground(new java.awt.Color(56, 111, 67));
        pic.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_kullanici.png")));

        lbUserName.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        lbUserName.setForeground(new java.awt.Color(127, 127, 127));
        lbUserName.setText("Dyt.Canan Karatay");

        lbRole.setForeground(new java.awt.Color(127, 127, 127));
        lbRole.setText("Diyetisyen");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cmdMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 419, Short.MAX_VALUE)
                .addComponent(pic, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lbUserName)
                    .addComponent(lbRole))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbUserName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbRole)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cmdMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Dietitian.Dashboard.Swing.FY_Button cmdMenu;
    private javax.swing.JLabel lbRole;
    private javax.swing.JLabel lbUserName;
    private Dietitian.Dashboard.Swing.FY_ImageAvatar pic;
    // End of variables declaration//GEN-END:variables
}
