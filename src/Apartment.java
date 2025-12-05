public class Apartment extends Property {
    private int rentalUnits;
    private double rent;

    public Apartment(int rentalUnits, double rent) {
        this.rentalUnits = rentalUnits;
        this.rent = rent;
    }

    @Override
    public double calculateIncome() {
        return rentalUnits * rent;
    }

}
