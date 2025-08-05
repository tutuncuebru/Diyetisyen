package Advisee.LoginAndSignUp.Utils.Datechooser.Listener;

import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateBetween;
import java.util.Date;

public interface FY_DateChooserListener {
    public void dateChanged(Date date, Advisee.LoginAndSignUp.Utils.Datechooser.Listener.FY_DateChooserAction action);

    public void dateBetweenChanged(FY_DateBetween date, Advisee.LoginAndSignUp.Utils.Datechooser.Listener.FY_DateChooserAction action);
}
