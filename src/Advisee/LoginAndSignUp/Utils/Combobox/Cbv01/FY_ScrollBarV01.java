package Advisee.LoginAndSignUp.Utils.Combobox.Cbv01;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JScrollBar;

public class FY_ScrollBarV01 extends JScrollBar {

    public FY_ScrollBarV01() {
        setUI(new FY_ScrollBarUI());
        setPreferredSize(new Dimension(8, 8));
        setForeground(new Color(180, 180, 180));
        setBackground(Color.WHITE);
        setUnitIncrement(20);
    }
}