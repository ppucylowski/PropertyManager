abstract class Property {
    private int id;
    private static int nextId = 1;

    public Property() {
        this.id = nextId++;
    }

    public abstract double calculateIncome();

    @Override
    public String toString() {
        return "Property #" + id + " | Income: " + calculateIncome();
    }
}
