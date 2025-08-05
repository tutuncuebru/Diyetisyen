package Advisee.LoginAndSignUp.Utils.Datechooser.Render;

import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateBetween;
import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserV01;
import java.util.Date;

public interface FY_DateChooserRender {
    public String renderLabelCurrentDate(FY_DateChooserV01 dateChooser, Date date);

    public String renderTextFieldDate(FY_DateChooserV01 dateChooser, Date date);

    public String renderTextFieldDateBetween(FY_DateChooserV01 dateChooser, FY_DateBetween dateBetween);

    public String renderDateCell(FY_DateChooserV01 dateChooser, Date date);
}
