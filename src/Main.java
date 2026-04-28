public static void main(String[] args) {

    System.out.println("=== Quantity Measurement App ===");

    QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
    QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

    System.out.println("Feet result → " + q1.add(q2, LengthUnit.FEET));
    System.out.println("Inches result → " + q1.add(q2, LengthUnit.INCH));
    System.out.println("Yards result → " + q1.add(q2, LengthUnit.YARDS));
}