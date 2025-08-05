
public class Building extends Property {

    private String myAddress;

    public Building(String name, double cost, int yearPurchased, double assessedValue, String address) {
        super(name, cost, yearPurchased, assessedValue);
        this.myAddress = address;
    }

    public String getAddress() {
        return myAddress;
    }

    public void setAddress(String address) {
        this.myAddress = address;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Address: " + myAddress + "\n";
    }

}
