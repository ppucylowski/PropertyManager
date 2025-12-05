import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Property> p = new ArrayList<>();
        p.add(new Apartment(8, 525.75));
        p.add(new Farmland("pumpkin"));

        for (Property property : p) {
            System.out.println(property);
            if (property instanceof Farmland) {
                Farmland farmland = (Farmland) property;
                System.out.println("Total acreage required: " +farmland.calculateAcreage());

            }
        }
    }
}