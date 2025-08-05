package Advisee.Models;

import java.util.List;

public class AdviseeCreateSecondModel {
    public List<Object> Diseases;
    public List<Object> Allergies;
    public String Activity;
    public String Dietitian;

    public AdviseeCreateSecondModel(List<Object> diseases, List<Object> allergies, String activity,String dietitian) {
        this.Diseases = diseases;
        this.Allergies = allergies;
        this.Activity = activity;
        this.Dietitian = dietitian;
    }
}
