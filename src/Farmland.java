public class Farmland extends Property {
    private String crop;

    public Farmland(String crop) {
        this.crop = crop;
    }

    @Override
    public double calculateIncome() {
        double x = crop.length();
        return x * 250.0;
    }

    public int calculateAcreage() {
        return (crop.length() / 2);
    }
}
