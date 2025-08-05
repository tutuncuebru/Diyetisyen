package Dietitian.Dashboard.Swing.Table;

import Dietitian.Dashboard.Model.FY_ModelStudent;

public class FY_ModelAction {

    public FY_ModelStudent getStudent() {
        return student;
    }

    public void setStudent(FY_ModelStudent student) {
        this.student = student;
    }

    public FY_EventAction getEvent() {
        return event;
    }

    public void setEvent(FY_EventAction event) {
        this.event = event;
    }

    public FY_ModelAction(FY_ModelStudent student, FY_EventAction event) {
        this.student = student;
        this.event = event;
    }

    public FY_ModelAction() {
    }

    private FY_ModelStudent student;
    private FY_EventAction event;
}
