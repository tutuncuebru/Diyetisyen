package Advisee.LoginAndSignUp.Utils.Datechooser.Listener;

import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateBetween;

import java.util.Date;

public abstract class FY_DateChooserAdapter implements FY_DateChooserListener {

    @Override
    public void dateChanged(Date date, FY_DateChooserAction action) {
    }

    @Override
    public void dateBetweenChanged(FY_DateBetween date, FY_DateChooserAction action) {
    }
}