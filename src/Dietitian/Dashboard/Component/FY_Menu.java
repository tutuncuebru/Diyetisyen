package Dietitian.Dashboard.Component;

import Dietitian.Dashboard.Model.FY_ModelMenu;
import Dietitian.Dashboard.Swing.FY_MenuAnimation;
import Dietitian.Dashboard.Swing.FY_MenuItem;
import Dietitian.Dashboard.Swing.Scrollbar.FY_ScrollBarCustom;
import java.awt.Component;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.ImageIcon;
import net.miginfocom.swing.MigLayout;
import Dietitian.Dashboard.Event.FY_EventMenu;
import Dietitian.Dashboard.Event.FY_EventMenuSelected;
import Dietitian.Dashboard.Event.FY_EventShowPopupMenu;
import Utils.ColorPalette;

public class FY_Menu extends javax.swing.JPanel {

    public boolean isShowMenu() {
        return showMenu;
    }

    public void addEvent(FY_EventMenuSelected event) {
        this.event = event;
    }

    public void setEnableMenu(boolean enableMenu) {
        this.enableMenu = enableMenu;
    }

    public void setShowMenu(boolean showMenu) {
        this.showMenu = showMenu;
    }

    public void addEventShowPopup(FY_EventShowPopupMenu eventShowPopup) {
        this.eventShowPopup = eventShowPopup;
    }

    private final MigLayout layout;
    private FY_EventMenuSelected event;
    private FY_EventShowPopupMenu eventShowPopup;
    private boolean enableMenu = true;
    private boolean showMenu = true;

    public FY_Menu() {
        initComponents();
        setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setVerticalScrollBar(new FY_ScrollBarCustom());
        layout = new MigLayout("wrap, fillx, insets 0", "[fill]", "[]0[]");
        panel.setLayout(layout);
    }

    public void initMenuItem() {
        addMenu(new FY_ModelMenu(new ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_home.png")),  "Ana Sayfa"));
        addMenu(new FY_ModelMenu(new ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_danisanlar.png")),  "Danışanlar"));
        addMenu(new FY_ModelMenu(new ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_menuler.png")), "Menüler", "Kahvaltı", "Öğle Yemeği", "Akşam Yemeği","Ara Öğün"));
        addMenu(new FY_ModelMenu(new ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_randevular.png")),  "Randevular", "Randevu Listesi", "Randevu Ekle"));
        addMenu(new FY_ModelMenu(new ImageIcon(getClass().getResource("/Dietitian/Dashboard/Icon/fy_diyetListeleri.png")),"Diyet Listeleri","Diyet Oluştur","Mevcut Diyet Listeleri"));

    }

    private void addMenu(FY_ModelMenu menu) {
        panel.add(new FY_MenuItem(menu, getEventMenu(), event, panel.getComponentCount()), "h 40!");
    }

    private FY_EventMenu getEventMenu() {
        return new FY_EventMenu() {
            @Override
            public boolean menuPressed(Component com, boolean open) {
                if (enableMenu) {
                    if (isShowMenu()) {
                        if (open) {
                            new FY_MenuAnimation(layout, com).openMenu();
                        } else {
                            new FY_MenuAnimation(layout, com).closeMenu();
                        }
                        return true;
                    } else {
                        eventShowPopup.showPopup(com);
                    }
                }
                return false;
            }
        };
    }

    public void hideallMenu() {
        for (Component com : panel.getComponents()) {
            FY_MenuItem item = (FY_MenuItem) com;
            if (item.isOpen()) {
                new FY_MenuAnimation(layout, com, 500).closeMenu();
                item.setOpen(false);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sp = new javax.swing.JScrollPane();
        panel = new javax.swing.JPanel();
        profile1 = new Dietitian.Dashboard.Component.FY_Profile();

        sp.setBorder(null);
        sp.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        panel.setOpaque(false);

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 312, Short.MAX_VALUE)
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 523, Short.MAX_VALUE)
        );

        sp.setViewportView(panel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sp, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
            .addComponent(profile1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(profile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sp))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
protected void paintComponent(Graphics grphcs) {
    Graphics2D g2 = (Graphics2D) grphcs;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    GradientPaint gra = new GradientPaint(0, 0, ColorPalette.DarkCuteGreen, getWidth(), 0, ColorPalette.DarkCuteGreen);
    g2.setPaint(gra);
    g2.fillRect(0, 0, getWidth(), getHeight());
    super.paintComponent(grphcs);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panel;
    private Dietitian.Dashboard.Component.FY_Profile profile1;
    private javax.swing.JScrollPane sp;
    // End of variables declaration//GEN-END:variables
}
