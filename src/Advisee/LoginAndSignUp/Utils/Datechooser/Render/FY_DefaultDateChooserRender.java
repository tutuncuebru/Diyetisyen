package Advisee.LoginAndSignUp.Utils.Datechooser.Render;

import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateBetween;
import Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserV01;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FY_DefaultDateChooserRender implements Advisee.LoginAndSignUp.Utils.Datechooser.Render.FY_DateChooserRender {

    @Override
    public String renderLabelCurrentDate(FY_DateChooserV01 dateChooser, Date date) {
        return "Bügün : " + dateChooser.getDateFormat().format(date);
    }

    @Override
    public String renderTextFieldDate(FY_DateChooserV01 dateChooser, Date date) {
        return dateChooser.getDateFormat().format(date);
    }

    @Override
    public String renderTextFieldDateBetween(FY_DateChooserV01 dateChooser, FY_DateBetween dateBetween) {
        if (dateBetween.getToDate() != null) {
            if (dateBetween.getFromDate().compareTo(dateBetween.getToDate()) == 0) {
                return dateChooser.getDateFormat().format(dateBetween.getFromDate());
            } else {
                return dateChooser.getDateFormat().format(dateBetween.getFromDate()) + dateChooser.getBetweenCharacter() + dateChooser.getDateFormat().format(dateBetween.getToDate());
            }
        } else {
            return dateChooser.getDateFormat().format(dateBetween.getFromDate());
        }
    }

    @Override
    public String renderDateCell(FY_DateChooserV01 dateChooser, Date date) {
        DateFormat df = new SimpleDateFormat("d");
        return df.format(date);
    }
}
