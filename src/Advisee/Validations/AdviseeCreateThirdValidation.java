
package Advisee.Validations;

import Advisee.Models.AdviseeCreateThirdModel;
import Database.Services.AdviseeService;

// Danışan kayıt sayfasının üçüncü bölümünde veriyi çekerken uyguladığımız kurallar. 
// Örnek olarak enmail adresini doğru formatta girmesisni zorunlu kılmak.
public class AdviseeCreateThirdValidation {
    AdviseeCreateThirdModel adviseeCreateThirdModel;
    AdviseeService adviseeService;
    
    public AdviseeCreateThirdValidation(AdviseeCreateThirdModel danisanCreateThirdModel){
        this.adviseeCreateThirdModel = danisanCreateThirdModel;
        this.adviseeService = new AdviseeService();
    }
    
    public String Error() {
        if (Utils.Utils.isEmpty(this.adviseeCreateThirdModel.Email,this.adviseeCreateThirdModel.Username,this.adviseeCreateThirdModel.Tel,this.adviseeCreateThirdModel.Password,this.adviseeCreateThirdModel.PasswordAgain )) {
            return "Lütfen boş geçmeye çalışmayın!";
        }else if(!Utils.Utils.isValidEmail(this.adviseeCreateThirdModel.Email)){
            return "Lütfen geçerli bir email adresi girin!";
        }else if(!Utils.Utils.isControlTel(this.adviseeCreateThirdModel.Tel)){
            return "Lütfen geçerli bir telefon numarası girin!";
        }else if(this.adviseeService.controlAdvisee(this.adviseeCreateThirdModel.Username)){
            return "Kullanıcı adı kullanılmaktadır. Lütfen farklı bir kullanıcı adı giriniz!";
        }
        else if(!Utils.Utils.isMatchPassword(this.adviseeCreateThirdModel.Password, this.adviseeCreateThirdModel.PasswordAgain)){
            return "Şifreler eşleşmiyor!";
        }else {
            return null;
        }
    }
}