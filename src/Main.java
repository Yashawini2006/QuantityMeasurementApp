public class Main {

    public static void main(String[] args) {

        System.out.println("=== Quantity Measurement App ===");

        // Weight equality
        QuantityWeight w1 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight w2 = new QuantityWeight(1000.0, WeightUnit.GRAM);

        System.out.println("1 kg == 1000 g → " + w1.equals(w2));

        // Conversion
        System.out.println("1 kg to pound → " + w1.convertTo(WeightUnit.POUND));

        // Addition
        QuantityWeight w3 = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight w4 = new QuantityWeight(2.0, WeightUnit.POUND);

        System.out.println("Addition → " + w3.add(w4));
        System.out.println("Addition (GRAM) → " + w3.add(w4, WeightUnit.GRAM));
    }
}