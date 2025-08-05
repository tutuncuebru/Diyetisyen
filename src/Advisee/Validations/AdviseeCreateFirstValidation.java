package Advisee.Validations;

import Advisee.Models.AdviseeCreateFirstModel;
import Utils.Utils;
import java.time.LocalDate;


// Danışan kayıt sayfasının ilk bölümünde veriyi çekerken uyguladığımız kurallar. 
// Örnek olarak cinsiyetin seçilmesini zorunlu kılmak.
public class AdviseeCreateFirstValidation {
    AdviseeCreateFirstModel adviseeCreateFirstModel;

    public AdviseeCreateFirstValidation(AdviseeCreateFirstModel danisanCreateFirstModel) {
        this.adviseeCreateFirstModel = danisanCreateFirstModel;
    }

    public String Error() {
        if (Utils.isEmpty(this.adviseeCreateFirstModel.Name, this.adviseeCreateFirstModel.Surname, this.adviseeCreateFirstModel.Gender, this.adviseeCreateFirstModel.Birthday, this.adviseeCreateFirstModel.Height, this.adviseeCreateFirstModel.Weight)) {
            return "Lütfen boş geçmeye çalışmayın!";
        } else if ("Cinsiyet".equals(this.adviseeCreateFirstModel.Gender)) {
            return "Lütfen bir cinsiyet seçin!";
        } else {
            LocalDate birthday = Utils.parseBirthday(this.adviseeCreateFirstModel.Birthday);
            if (birthday.isBefore(LocalDate.now().minusYears(120))){
                return "Lütfen geçerli bir doğum tarihi girin! (120 yıldan daha eski olamaz)";
            }else if(birthday.isAfter(LocalDate.now())){
                return "Geçerli bir doğum tarihi girin! (Gelecek tarih olamaz)";
            }else if (Utils.isValidFloat(this.adviseeCreateFirstModel.Height) || Utils.isValidFloat(this.adviseeCreateFirstModel.Weight)) {
                return "Lütfen negatif değer girmeyin!";
            } else {
                return null;
            }
        }
    }
}