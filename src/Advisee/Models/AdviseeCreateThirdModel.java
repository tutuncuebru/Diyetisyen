package Advisee.Models;

public class AdviseeCreateThirdModel {
    public String Email;
    public String Tel;
    public String Username;
    public String Password;
    public String PasswordAgain;

    public AdviseeCreateThirdModel(String email, String tel, String username, String password, String passwordAgain) {
        this.Email = email;
        this.Tel = tel;
        this.Username = username;
        this.Password = password;
        this.PasswordAgain = passwordAgain;
    }
}
