
package Advisee.Models;

public class AdviseeCreateFirstModel {

    public String Name;
    public String Surname;
    public String Birthday;
    public String Gender;
    public String Height;
    public String Weight;
    
    public AdviseeCreateFirstModel(String Name, String Surname, String Birthday, String Gender, String Height, String Weight) {
        this.Name = Name;
        this.Surname = Surname;
        this.Birthday = Birthday;
        this.Gender = Gender;
        this.Height = Height;
        this.Weight = Weight;
    }
}
