
public class Art extends Property {

    private String myArtist;
    private int myYearCreated;

    public Art(String name, double cost, int yearPurchased, double assessedValue, String artist, int yearCreated) {
        super(name, cost, yearPurchased, assessedValue);
        this.myArtist = artist;
        this.myYearCreated = yearCreated;
    }

    public String getArtist() {
        return myArtist;
    }

    public void setArtist(String artist) {
        this.myArtist = artist;
    }

    public int getYearCreated() {
        return myYearCreated;
    }

    public void setYearCreated(int yearCreated) {
        this.myYearCreated = yearCreated;
    }

    @Override
    public String toString() {
        return super.toString() + "\n"
                + "Artist: " + myArtist + "\n"
                + "Year Created: " + myYearCreated + "\n";
    }
}
