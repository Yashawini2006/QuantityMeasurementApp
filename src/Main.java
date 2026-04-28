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

        // Convert method (from UC5)
        public double convertTo(LengthUnit targetUnit) {
            if (targetUnit == null) throw new IllegalArgumentException("Target unit null");
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");

            double inFeet = unit.toFeet(value);
            return targetUnit.fromFeet(inFeet);
        }

        // 🔥 NEW: ADD METHOD
        public QuantityLength add(QuantityLength other) {

            if (other == null) {
                throw new IllegalArgumentException("Second operand cannot be null");
            }

            if (!Double.isFinite(this.value) || !Double.isFinite(other.value)) {
                throw new IllegalArgumentException("Invalid numeric value");
            }

            // Convert both to feet
            double thisFeet = this.unit.toFeet(this.value);
            double otherFeet = other.unit.toFeet(other.value);

            // Add
            double sumFeet = thisFeet + otherFeet;

            // Convert back to this unit
            double result = this.unit.fromFeet(sumFeet);

            return new QuantityLength(result, this.unit);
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

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static void main(String[] args) {

        System.out.println("=== Quantity Measurement App ===");

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

        QuantityLength result1 = q1.add(q2);
        System.out.println("1 ft + 12 inch = " + result1);

        QuantityLength q3 = new QuantityLength(12.0, LengthUnit.INCH);
        QuantityLength q4 = new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength result2 = q3.add(q4);
        System.out.println("12 inch + 1 ft = " + result2);

        QuantityLength q5 = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength q6 = new QuantityLength(3.0, LengthUnit.FEET);

        System.out.println("1 yard + 3 feet = " + q5.add(q6));
    }
}