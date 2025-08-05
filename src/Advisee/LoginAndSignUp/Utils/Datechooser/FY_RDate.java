package Advisee.LoginAndSignUp.Utils.Datechooser;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class FY_RDate {
    
    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public FY_RDate(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public FY_RDate(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        init(calendar);
    }

    public FY_RDate(Calendar calendar) {
        init(calendar);
    }

    public FY_RDate() {
        init(Calendar.getInstance());
    }

    public void init(Calendar calendar) {
        day = calendar.get(Calendar.DATE);
        month = calendar.get(Calendar.MONTH) + 1;
        year = calendar.get(Calendar.YEAR);
    }

    private int day;
    private int month;
    private int year;

    public int compareTo(Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate date) {
        return toDate().compareTo(date.toDate());
    }

    @Override
    public String toString() {
        return year + "" + month + "" + day;
    }

    public boolean equals(Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate date) {
        return year == date.getYear() && month == date.getMonth() && day == date.getDay();
    }

    public boolean isBetweenOf(Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate from, Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate to) {
        Date date = toDate();
        return date.after(from.toDate()) && date.before(to.toDate());
    }

    public Date toDate() {
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        String st = day + "-" + month + "-" + year;
        try {
            return df.parse(st);
        } catch (ParseException e) {
            throw new RuntimeException("Date format error");
        }
    }

    public Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate copy() {
        return new Advisee.LoginAndSignUp.Utils.Datechooser.FY_RDate(day, month, year);
    }
}
