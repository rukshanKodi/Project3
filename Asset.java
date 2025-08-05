
public class Asset {

    private String asstName;
    private double asstCost;
    private int asstYPurchased;

    public Asset(String name, double cost, int yearPurchased) {
        this.asstName = name;
        this.asstCost = cost;
        this.asstYPurchased = yearPurchased;
    }

    public String getName() {
        return asstName;
    }

    public void setName(String name2) {
        this.asstName = name2;
    }

    public double getCost() {
        return asstCost;
    }

    public void setCost(double cost) {
        this.asstCost = cost;
    }

    public int getYearPurchased() {
        return asstYPurchased;
    }

    public void setYearPurchased(int yearPurchased) {
        this.asstYPurchased = yearPurchased;
    }

    public double amortizedCost(int currentYear) {
        return asstCost / (currentYear - asstYPurchased);
    }

    public double computeValue() {
        return asstCost;
    }

    @Override
    public String toString() {
        return "Asset Name: " + asstName + "\n"
                + "Cost: $" + asstCost + "\n"
                + "Year Purchased: " + asstYPurchased;
    }

}
