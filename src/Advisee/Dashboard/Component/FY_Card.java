package Advisee.Dashboard.Component;

import Advisee.Dashboard.Model.FY_ModelCard;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;
import Advisee.Dashboard.Shadow.FY_ShadowRenderer;
import Advisee.Dashboard.Shadow.FY_ShadowType;

public class FY_Card extends javax.swing.JPanel {
    
    public FY_ShadowType getShadowType() {
        return shadowType;
    }

    public void setShadowType(FY_ShadowType shadowType) {
        this.shadowType = shadowType;
    }

    public int getShadowSize() {
        return shadowSize;
    }

    public void setShadowSize(int shadowSize) {
        this.shadowSize = shadowSize;
    }

    public float getShadowOpacity() {
        return shadowOpacity;
    }

    public void setShadowOpacity(float shadowOpacity) {
        this.shadowOpacity = shadowOpacity;
    }

    public Color getShadowColor() {
        return shadowColor;
    }

    public void setShadowColor(Color shadowColor) {
        this.shadowColor = shadowColor;
    }

    private FY_ShadowType shadowType = FY_ShadowType.CENTER;
    private int shadowSize = 6;
    private float shadowOpacity = 0.5f;
    private Color shadowColor = Color.BLACK;

    public Color getColorGradient() {
        return colorGradient;
    }

    public void setColorGradient(Color colorGradient) {
        this.colorGradient = colorGradient;
    }

    private Color colorGradient;

    public FY_Card() {
        initComponents();
        setOpaque(false);
        setBackground(new Color(112, 69, 246));
        colorGradient = new Color(255, 255, 255);
      
    }

    public void setData(FY_ModelCard data) {
        DecimalFormat df = new DecimalFormat("#,##0.##");
        lbTitle.setText(data.getTitle());
        lbValues.setText(df.format(data.getValues()));
        lbIcon.setIcon(data.getIcon());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitle = new javax.swing.JLabel();
        lbValues = new javax.swing.JLabel();
        lbIcon = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setAlignmentX(0.0F);
        setPreferredSize(new java.awt.Dimension(257, 188));

        lbTitle.setFont(new java.awt.Font("Century Gothic", 1, 16)); // NOI18N
        lbTitle.setForeground(new java.awt.Color(225, 225, 225));
        lbTitle.setText("Title");

        lbValues.setFont(new java.awt.Font("Century Gothic", 1, 30)); // NOI18N
        lbValues.setForeground(new java.awt.Color(225, 225, 225));
        lbValues.setText("Values");

        lbIcon.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(lbIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(lbTitle)))
                .addContainerGap(97, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lbValues, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lbIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbValues, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

//    @Override
//    protected void paintComponent(Graphics grphcs) {
//        Graphics2D g2 = (Graphics2D) grphcs;
//        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//        GradientPaint gra = new GradientPaint(0, getHeight(), getBackground(), getWidth(), 0, colorGradient);
//        g2.setPaint(gra);
//        g2.fillRect(0, 0, getWidth(), getHeight());
//        super.paintComponent(grphcs);
//    }
   @Override
protected void paintComponent(Graphics grphcs) {
    createShadow(grphcs);
    super.paintComponent(grphcs);
    // Title'i kartın ortasına yerleştirme
    int titleWidth = lbTitle.getPreferredSize().width;
    int titleHeight = lbTitle.getPreferredSize().height;
    int panelWidth = getWidth();
    int panelHeight = getHeight();
    int titleX = (panelWidth - titleWidth) / 2;
    int titleY = (panelHeight - titleHeight) / 2 + titleHeight ;
    lbTitle.setBounds(titleX, titleY, titleWidth, titleHeight);
    int valuesWidth = lbValues.getPreferredSize().width;
    int valuesHeight = lbValues.getPreferredSize().height;
    int valuesX = (panelWidth - valuesWidth) / 2;
    int valuesY = (panelHeight - valuesHeight) / 2 + titleHeight + 40; 
    lbValues.setBounds(valuesX, valuesY, valuesWidth, valuesHeight);
    int iconWidth = lbIcon.getPreferredSize().width;
    int iconHeight = lbIcon.getPreferredSize().height;
    int iconX = (panelWidth - iconWidth) / 2;
    int iconY = (panelHeight - iconHeight) / 2 - iconHeight +20; 
    lbIcon.setBounds(iconX, iconY, iconWidth, iconHeight);
}


    private void createShadow(Graphics grphcs) {
        Graphics2D g2 = (Graphics2D) grphcs;
        int size = shadowSize * 2;
        int x = 0;
        int y = 0;
        int width = getWidth() - size;
        int height = getHeight() - size;
        
        if (null == shadowType) {
            x = shadowSize;
            y = shadowSize;
        } else switch (shadowType) {
            case TOP -> {
                x = shadowSize;
                y = size;
            }
            case BOT -> {
                x = shadowSize;
                y = 0;
            }
            case TOP_LEFT -> {
                x = size;
                y = size;
            }
            case TOP_RIGHT -> {
                x = 0;
                y = size;
            }
            case BOT_LEFT -> {
                x = size;
                y = 0;
            }
            case BOT_RIGHT -> {
                x = 0;
                y = 0;
            }
            default -> {
                x = shadowSize;
                y = shadowSize;
            }
        }
        
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(getBackground());
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.fillRoundRect(0, 0, width, height, 10, 10);
        //g.fillOval(0, 0, width, width);
        
        FY_ShadowRenderer render = new FY_ShadowRenderer(shadowSize, shadowOpacity, shadowColor);
        g2.drawImage(render.createShadow(img), 0, 0, null);
        g2.drawImage(img, x, y, null);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lbIcon;
    private javax.swing.JLabel lbTitle;
    private javax.swing.JLabel lbValues;
    // End of variables declaration//GEN-END:variables
}
