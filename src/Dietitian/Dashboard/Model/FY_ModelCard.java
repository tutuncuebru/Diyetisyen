package Dietitian.Dashboard.Model;

import javax.swing.Icon;

public class FY_ModelCard {

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getValues() {
        return values;
    }

    public void setValues(double values) {
        this.values = values;
    }

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public FY_ModelCard(String title, double values, Icon icon) {
        this.title = title;
        this.values = values;
        this.icon = icon;
    }
    
    public FY_ModelCard(String title, double values) {
        this.title = title;
        this.values = values;
    }

    public FY_ModelCard() {
    }

    private String title;
    private double values;
    private Icon icon;
}
