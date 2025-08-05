package Advisee.LoginAndSignUp.Utils.Datechooser;

class FY_ErrorCheck {
    public static boolean checkDate(FY_RDate date) throws FY_DateChooserException {
        if (date.getMonth() > 12) {
            throw new Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserException("Invalid month " + date.getMonth() + ">12");
        } else if (date.getMonth() < 1) {
            throw new Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserException("Invalid month " + date.getMonth() + "<1");
        } else if (date.getYear() < 1) {
            throw new Advisee.LoginAndSignUp.Utils.Datechooser.FY_DateChooserException("Invalid year " + date.getYear() + "<1");
        }
        return true;
    }
}
