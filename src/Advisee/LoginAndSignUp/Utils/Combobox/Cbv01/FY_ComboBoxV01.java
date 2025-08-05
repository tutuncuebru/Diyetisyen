package Advisee.LoginAndSignUp.Utils.Combobox.Cbv01;

import javax.swing.JComboBox;

public class FY_ComboBoxV01<E> extends JComboBox<E> {

    public FY_ComboBoxV01() {
        setUI(new FY_ComboBoxV01UI());
    }
}
