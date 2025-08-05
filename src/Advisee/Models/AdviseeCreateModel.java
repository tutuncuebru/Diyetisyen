package Advisee.Models;

public class AdviseeCreateModel {
    
    public AdviseeCreateFirstModel adviseeCreateFirstModel;
    public AdviseeCreateSecondModel adviseeCreateSecondModel;
    public AdviseeCreateThirdModel adviseeCreateThirdModel;
    
    public AdviseeCreateModel(AdviseeCreateFirstModel adviseeCreateFirstModel, AdviseeCreateSecondModel adviseeCreateSecondModel, AdviseeCreateThirdModel adviseeCreateThirdModel){
        this.adviseeCreateFirstModel = adviseeCreateFirstModel;
        this.adviseeCreateSecondModel = adviseeCreateSecondModel;
        this.adviseeCreateThirdModel = adviseeCreateThirdModel;
    }
}
