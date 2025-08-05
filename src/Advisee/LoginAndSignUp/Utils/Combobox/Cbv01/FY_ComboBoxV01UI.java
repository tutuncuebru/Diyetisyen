package Advisee.LoginAndSignUp.Utils.Combobox.Cbv01;

import Utils.ColorPalette;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;
import javax.swing.BorderFactory;

public class FY_ComboBoxV01UI extends BasicComboBoxUI {

    @Override
    public void installUI(JComponent jc) {
        super.installUI(jc);
        JTextField txt = (JTextField) comboBox.getEditor().getEditorComponent();
        txt.setBackground(new Color(230, 245, 241));
        txt.setForeground(new Color(122, 140, 141));
        
       
        AutoCompleteDecorator.decorate(comboBox);
        txt.setSelectionColor(ColorPalette.LightBlue);
        txt.setForeground(ColorPalette.DarkGreen);
        txt.setOpaque(false);
        comboBox.setBackground(ColorPalette.VeryLightBlue);
        comboBox.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    protected JButton createArrowButton() {return new ArrowButton();}

    @Override
    protected ComboPopup createPopup() {return new ComboSuggestionPopup(comboBox);}

    @Override
    protected ListCellRenderer createRenderer() {
        return (ListCellRenderer) (JList jlist, Object e, int i, boolean bln, boolean bln1) -> {
            String text = e == null ? "" : e.toString();
            JLabel label = new JLabel(text);
            label.setFont(comboBox.getFont());
            if (i >= 0) {
                label.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
            } else {
                label.setBorder(null);
            }
            if (bln) {
                label.setOpaque(true);
                label.setBackground(ColorPalette.LightBlue);
                label.setForeground(ColorPalette.DarkGreen);
            }
            return label;
        };
    }

    @Override
    public void paintCurrentValueBackground(Graphics grphcs, Rectangle rctngl, boolean bln) {
    }
    private class ComboSuggestionPopup extends BasicComboPopup {
        public ComboSuggestionPopup(JComboBox combo) {
            super(combo);
            setBorder(new javax.swing.border.LineBorder(new Color(174,174,174),0));
        }

        @Override
        protected JScrollPane createScroller() {
            JScrollPane scroll = super.createScroller();
            list.setBackground(Color.WHITE);
            FY_ScrollBarV01 sb = new FY_ScrollBarV01();
            sb.setPreferredSize(new Dimension(12, 70));
            scroll.setVerticalScrollBar(sb);
            FY_ScrollBarV01 sbH = new FY_ScrollBarV01();
            sbH.setOrientation(JScrollBar.HORIZONTAL);
            scroll.setHorizontalScrollBar(sbH);
            scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            return scroll;
        }
    }

    private class ArrowButton extends JButton {

        public ArrowButton() {
            setContentAreaFilled(false);
            setBackground(new Color(150, 150, 150));
        }

        @Override
        public void paint(Graphics grphcs) {
            super.paint(grphcs);
            Graphics2D g2 = (Graphics2D) grphcs.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int width = getWidth();
            int height = getHeight();
            int sizeX = 12;
            int sizeY = 8;
            int x = (width - sizeX) / 2;
            int y = (height - sizeY) / 2;
            int px[] = {x, x + sizeX, x + sizeX / 2};
            int py[] = {y, y, y + sizeY};
            g2.setColor(getBackground());
            g2.fillPolygon(px, py, px.length);
            g2.dispose();
        }
    }
}
