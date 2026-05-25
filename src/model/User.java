package model;
class User{

   private String name;
   private Portfolio portfolio;

   public User(String name ; double initailBalance){

    this.name=name;
    portfolio = new portfolio(initailBalance);

   }
   
   public String getName(){
    return name;
   }

   public Portfolio getPortfolio(){
    return portfolio;
   }

}