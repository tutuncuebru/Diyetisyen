package Advisee.Validations;

import Advisee.Models.AdviseeCreateSecondModel;

// Danışan kayıt sayfasının ikinci bölümünde veriyi çekerken uyguladığımız kurallar. 
// Örnek olarak bir diyetisyen seçilmesini zorunlu kılmak.
public class AdviseeCreateSecondValidation {
    AdviseeCreateSecondModel adviseeCreateSecondModel;
    
    public AdviseeCreateSecondValidation(AdviseeCreateSecondModel danisanCreateSecondModel){
        this.adviseeCreateSecondModel = danisanCreateSecondModel;
    }
    
    public String Error() {
        if (Utils.Utils.isEmpty(this.adviseeCreateSecondModel.Dietitian, this.adviseeCreateSecondModel.Activity)) {
            return "Lütfen boş geçmeye çalışmayın!";
        }else if("Günlük Aktivite".equals(this.adviseeCreateSecondModel.Activity)){
            return "Lütfen bir günlük aktivite seçin!";
        }else if("Diyetisyenler".equals(this.adviseeCreateSecondModel.Dietitian)){
            return "Lütfen bir diyetisyen seçin!";
        }else {
            return null;
        }
    }
}
