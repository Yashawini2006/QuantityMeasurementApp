public class Main {

    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {

            if (unit == null) throw new IllegalArgumentException("Unit cannot be null");
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");

            this.value = value;
            this.unit = unit;
        }

        // Convert
        public QuantityLength convertTo(LengthUnit targetUnit) {
            double base = unit.toBase(value);
            double result = targetUnit.fromBase(base);
            return new QuantityLength(result, targetUnit);
        }

        // Add (UC6)
        public QuantityLength add(QuantityLength other) {
            return add(other, this.unit);
        }

        // Add with target (UC7)
        public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {

            if (other == null) throw new IllegalArgumentException("Other null");
            if (targetUnit == null) throw new IllegalArgumentException("Target null");

            double thisBase = this.unit.toBase(this.value);
            double otherBase = other.unit.toBase(other.value);

            double sum = thisBase + otherBase;

            double result = targetUnit.fromBase(sum);

            return new QuantityLength(result, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {

            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            QuantityLength other = (QuantityLength) obj;

            return Double.compare(
                    this.unit.toBase(this.value),
                    other.unit.toBase(other.value)
            ) == 0;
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

        System.out.println("Convert: " + q1.convertTo(LengthUnit.INCH));
        System.out.println("Add (same unit): " + q1.add(q2));
        System.out.println("Add (target YARD): " + q1.add(q2, LengthUnit.YARDS));
        System.out.println("Equals: " + q1.equals(q2));
    }
}