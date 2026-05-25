package model;
import java.util.HashMap;
import java.util.Map;

class Portfolio{

    private double balance;
    private Map<Stock,Integer> holding;

    
    public portfolio(double balance){
        this.balance=balance;
        holding = new HashMap<>();
    }

    public double  getBalance(){
        return balance;
    }

    public void addStock(Stock stock, int quantity){

        holding.put(stock,holding.getOrDefault(stock,0)+quantity);
    }

    public Map<Stock,Integer> getHolding(){
        return holding;
    }

    public double calculateTotalValue(){

        double total = balance;

        for(Stock stock : holding.keyset()){

            int qty = holding.get(stock);
            total+=stock.getPrice()*qty;
        }
        return total;
    }

    public boolean buyStock(Stock stock , int quantity){

        double totalCost = stock.getPrice()*quantity;

        if(balance < totalCost){
            System.out.println(" Insufficient Balance !");
            return false;
        }

        balance-=totalCost;
        holding.put(stock,holding.getOrDefault(stock,0)+quantity);
        System.out.println("Bought" + quantity + "Sharres of " + stock.getSymbol());
        return true;
    }
    public boolean sellStock(Stock stock, int qty){

        if(!holding.containsKey(stock) || holding.get(stock)<quantity){
            System.out.println("Not enough shares to sell!");
            return false;
        }

        double totalCost = stock.getPrice()*qty;
        balance+=totalCost;

        int remaining = holding.get(stock)-qty;

        if(remaining ==0){
            holding.remove(stock);
        }else{
            holding.put(stock,remaining);
        }

        System.out.println("Sold "+qty+" shares of "+stock.getSymbol() );
        return ture;
    }

    public void showPerformance(double oldValue){

        double newValue = calculateTotalValue();
        double profit = newValue - oldValue;

         System.out.println( "\n Portfolio PerFormance");
         System.out.println( "Pervious Value"+oldValue);
       System.out.println("Current Value"+newValue );

       if(profit>0){
        System.out.println( "Profit :"+profit);

       }else if(profit <0){
        System.out.println( "Loss :"+Math.abs(profit));
       }else{
        System.out.println( "No Profit No Loss");
       }


    }
    

    public void displayPortfolio(){

        System.out.println("\n Portfolio Details");
        System.out.println("Case Balance :"+balance);

        if(holding.isEmpty()){
            System.out.println("No Stock owend!");
            return;
        }

        for(Stock stock : holding.keyset()){

            System.out.println(stock+"\t |Qty :"+holding.get(stock));
        }

        System.out.println("Total portfolio value : "  + calculateTotalValue() );
    }

}