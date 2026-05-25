package app;
import model.User;
import model.Stock;
import service.MarketService;
class MainApp{

    public static void main(String args [])throws InterruptedException{

        User user = new User ("Logesh",50000);

        Stock tcs = MarketService.getStock("TCS");
         Stock info = MarketService.getStock("INFO");

         MarketService.displayMaket();

         user.getPortfolio().buyStock(tcs,2);
        user.getPortfolio().buyStock(info,1);

        user.getPortfolio.displayPortfolio();

        user.getPortfolio().sellStock(tcs,1);

        user.getPortfolio().displayPortfolio();

        Thread.sleep(2000);
        MarketService.updateMarketPrice();
        MarketService.displayMaket();

        user.getPortfolio().showPerformance(100000);

          


    }
}