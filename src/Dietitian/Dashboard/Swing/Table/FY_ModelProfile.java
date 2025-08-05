package Dietitian.Dashboard.Swing.Table;

import javax.swing.Icon;

public class FY_ModelProfile {

    public Icon getIcon() {
        return icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public FY_ModelProfile(Icon icon, String name) {
        this.icon = icon;
        this.name = name;
    }

    public FY_ModelProfile() {
    }

    private Icon icon;
    private String name;
}
