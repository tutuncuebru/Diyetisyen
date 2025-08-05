package Advisee.Models;

public class AdviseeModel {
    public String Name;
    public String Surname;
    public String Birthday;
    public float Height;
    public float starting_weight;
    public float current_weight;
    public String Username;
    public String Password;
    public String Email;
    public String Activity;
    public String Tel;
    public int success;
    
    public AdviseeModel(String name, String surname, String birthday, float height, float starting_weight, float current_weight, String username, String password, String email, String activity, String tel, int success) {
        this.Name = name;
        this.Surname = surname;
        this.Birthday = birthday;
        this.Height = height;
        this.starting_weight = starting_weight;
        this.current_weight = current_weight;
        this.Username = username;
        this.Password = password;
        this.Email = email;
        this.Activity = activity;
        this.Tel = tel;
        this.success = success;
    }
}