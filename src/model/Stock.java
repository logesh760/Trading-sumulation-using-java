package model;
class Stock{

   
  private String symbol;
  private String name;
  private double price;

  public Stock(String symbol,String name,String price){
   this.symbol = symbol;
   this.name = name;
   this.price = price;
  }

  public String getName(){
   return name;
  }
  public String getSymbol(){
   return symbol;
  }
  public double getPrice(){
   return price;
  }
  public void setPrice(double price){
   this.price = price;
  }
  @override
  
  public String toString(){
   return symbol+"\t"+"("+name+")"+"\t ="+price;
  }
}