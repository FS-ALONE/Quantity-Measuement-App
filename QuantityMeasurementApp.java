public class QuantityMeasurementApp {

    // Step 1 — Enum for Units
    enum LengthUnit {

        FEET(1.0),          // Base unit
        INCH(1.0 / 12.0);   // 1 inch = 1/12 feet

        private final double conversionFactor;

        LengthUnit(double factor) {
            this.conversionFactor = factor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Step 2 — Generic Quantity Class
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        // Constructor
        public QuantityLength(double value, LengthUnit unit) {

            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (feet)
        private double toBaseUnit() {
            return value * unit.getConversionFactor();
        }

        // Override equals method
        @Override
        public boolean equals(Object obj) {

            // Same reference
            if (this == obj)
                return true;

            // Null and type check
            if (obj == null || getClass() != obj.getClass())
                return false;

            QuantityLength other = (QuantityLength) obj;

            // Compare after converting to base unit
            return Double.compare(
                    this.toBaseUnit(),
                    other.toBaseUnit()
            ) == 0;
        }
    }

    // Main method (Demo)
    public static void main(String[] args) {

        // 1 foot = 12 inches
        QuantityLength q1 =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength q2 =
                new QuantityLength(12.0, LengthUnit.INCH);

        boolean result1 = q1.equals(q2);

        System.out.println(
                "1 foot == 12 inches : " + result1
        );

        // Same-unit equality
        QuantityLength q3 =
                new QuantityLength(1.0, LengthUnit.INCH);

        QuantityLength q4 =
                new QuantityLength(1.0, LengthUnit.INCH);

        boolean result2 = q3.equals(q4);

        System.out.println(
                "1 inch == 1 inch : " + result2
        );
    }
}