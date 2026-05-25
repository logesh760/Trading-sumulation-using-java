import java.util.Map;
import java.util.HashMap;
import java.util.Random;

class MarketService{

 
private static Map<String,Stock> market = new HashMap<>();

static{

  market.put("TCS",new Stock("TCS","service",1000));
  market.put("INFO",new Stock("INFO","service",1000));


}
public static void updateMarketPrice(){

  Random rand = new  Random();

  for(Stack stack : market.values()){

    double changePercent = (rand.nextDouble()*10)-1;
    double newPrice = stock.getPrice()+(stock.getPrice()*changePercent/100);

    stack.setPrice(Math.round(newPrice*100.0)/100.0);
  }
  System.out.println("\n MarKet Prices update!");
}

public void displayMaket(){

  System.out.println("\n Market Data")

  for(Storck  s : market.keyset()){
    System.out.println(market.get(s));
  }
}

public Stock getStock(String symbol){
  return market.get(symbol.toUpperCase());
}

}