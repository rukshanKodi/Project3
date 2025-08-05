
public class Property extends Asset {

    private double myAssessedValue;

    public Property(String name, double cost, int yearPurchased, double assessedValue) {
        super(name, cost, yearPurchased);
        this.myAssessedValue = assessedValue;
    }

    public double getAssessedValue() {
        return myAssessedValue;
    }

    public void setAssessedValue(double value) {
        this.myAssessedValue = value;
    }

    @Override
    public double computeValue() {
        return myAssessedValue;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Assessed Value: $" + myAssessedValue;
    }

}
