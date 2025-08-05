package Dietitian.Dashboard.Swing.Scrollbar;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JScrollBar;

public class FY_ScrollBarCustom extends JScrollBar {

    public FY_ScrollBarCustom() {
        setUI(new FY_ModernScrollBarUI());
        setPreferredSize(new Dimension(5, 5));
        setForeground(new Color(94, 139, 231));
        setUnitIncrement(20);
        setOpaque(false);
    }
}
