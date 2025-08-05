package Dietitian.Models;

public class DietitianModel {
    public int Id;
    public String Name;
    public String Surname;
    public String Email;
    public String Tel;
    public String Username;
    public String Password;

    public DietitianModel(int id, String name, String surname, String email, String tel, String username, String password) {
        this.Id = id;
        this.Name = name;
        this.Surname = surname;
        this.Email = email;
        this.Tel = tel;
        this.Username = username;
        this.Password = password;
    }
}