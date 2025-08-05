package Advisee.Validations;

import Advisee.Models.AdviseeLoginModel;
import Database.Services.AdviseeService;

// Danışan girş bölümünde veriyi çekerken uyguladığımız kurallar. 
public class AdviseeLoginValidation {
    AdviseeService adviseeService = null;
    AdviseeLoginModel adviseeLoginModel;
    
    public AdviseeLoginValidation(AdviseeLoginModel adviseeLoginModel){
        this.adviseeService = new AdviseeService();
        this.adviseeLoginModel = adviseeLoginModel;
    }
    
     public String Error() {
         if (Utils.Utils.isEmpty(adviseeLoginModel.username, adviseeLoginModel.password)) {
             return "Lütfen boş geçmeye çalışmayın!";
         }else{
             return null;
         }
     }
}