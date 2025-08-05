public class Stock extends Asset {
    private String myTicker;
    private int myShares;
    private double myPrice;

    public Stock(String name, double cost, int yearPurchased, String ticker, int shares, double price) {
        super(name, cost, yearPurchased);
        this.myTicker = ticker;
        this.myShares = shares;
        this.myPrice = price;
    }

    public String getTicker() { return myTicker; }
    public void setTicker(String ticker) { this.myTicker = ticker; }

    public int getShares() { return myShares; }
    public void setShares(int shares) { this.myShares = shares; }

    public double getPrice() { return myPrice; }
    public void setPrice(double price) { this.myPrice = price; }

    @Override
    public double computeValue() {
        return myShares * myPrice;
    }

@Override
public String toString() {
    return super.toString() + "\n"
         + "Ticker: " + myTicker + "\n"
         + "Shares: " + myShares + "\n"
         + "Price: $" + myPrice + "\n";
}

}
