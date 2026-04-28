public class Main {

    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.393701 / 12.0);

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toFeet(double value) {
            return value * toFeet;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeet;
        }
    }

    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        // Conversion method
        public double convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) {
                throw new IllegalArgumentException("Target unit cannot be null");
            }

            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid numeric value");
            }

            double inFeet = unit.toFeet(value);
            return targetUnit.fromFeet(inFeet);
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;

            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;

            double thisFeet = this.unit.toFeet(this.value);
            double otherFeet = other.unit.toFeet(other.value);

            return Double.compare(thisFeet, otherFeet) == 0;
        }
    }

    // Static conversion API
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        return new QuantityLength(value, source).convertTo(target);
    }

    public static void main(String[] args) {

        System.out.println("=== Quantity Measurement App ===");

        System.out.println("1 Foot → Inches = " + convert(1.0, LengthUnit.FEET, LengthUnit.INCH));
        System.out.println("3 Yards → Feet = " + convert(3.0, LengthUnit.YARDS, LengthUnit.FEET));
        System.out.println("36 Inches → Yards = " + convert(36.0, LengthUnit.INCH, LengthUnit.YARDS));
        System.out.println("1 CM → Inches = " + convert(1.0, LengthUnit.CENTIMETERS, LengthUnit.INCH));

        // Equality check still works
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

        System.out.println("1 Foot == 12 Inches → " + q1.equals(q2));
    }
}