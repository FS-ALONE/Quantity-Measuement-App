public class QuantityMeasurementApp {

    // Enum with conversion factors (Base Unit = FEET)
    enum LengthUnit {

        FEET(1.0),

        INCHES(1.0 / 12.0),   // 1 inch = 1/12 feet

        YARDS(3.0),           // 1 yard = 3 feet

        CENTIMETERS(0.393701 / 12.0); // cm → inch → feet

        private final double conversionFactor;

        LengthUnit(double factor) {
            this.conversionFactor = factor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // QuantityLength Class
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value,
                              LengthUnit unit) {

            if (unit == null)
                throw new IllegalArgumentException(
                        "Unit cannot be null");

            if (!Double.isFinite(value))
                throw new IllegalArgumentException(
                        "Invalid numeric value");

            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (feet)
        private double toBaseUnit() {
            return value *
                   unit.getConversionFactor();
        }

        // Convert to another unit
        public QuantityLength convertTo(
                LengthUnit targetUnit) {

            if (targetUnit == null)
                throw new IllegalArgumentException(
                        "Target unit cannot be null");

            double baseValue =
                    toBaseUnit();

            double convertedValue =
                    baseValue /
                    targetUnit.getConversionFactor();

            return new QuantityLength(
                    convertedValue,
                    targetUnit);
        }

        // Static conversion method (UC5)
        public static double convert(
                double value,
                LengthUnit source,
                LengthUnit target) {

            if (!Double.isFinite(value))
                throw new IllegalArgumentException(
                        "Invalid numeric value");

            if (source == null ||
                target == null)
                throw new IllegalArgumentException(
                        "Units cannot be null");

            double baseValue =
                    value *
                    source.getConversionFactor();

            return baseValue /
                   target.getConversionFactor();
        }

        // UC6 — ADDITION METHOD
        public QuantityLength add(
                QuantityLength other) {

            if (other == null)
                throw new IllegalArgumentException(
                        "Second quantity cannot be null");

            // Convert both to base unit
            double baseSum =
                    this.toBaseUnit() +
                    other.toBaseUnit();

            // Convert result to first operand unit
            double resultValue =
                    baseSum /
                    this.unit.getConversionFactor();

            return new QuantityLength(
                    resultValue,
                    this.unit);
        }

        // Equality (unchanged)
        @Override
        public boolean equals(Object obj) {

            if (this == obj)
                return true;

            if (obj == null ||
                getClass() != obj.getClass())
                return false;

            QuantityLength other =
                    (QuantityLength) obj;

            return Double.compare(
                    this.toBaseUnit(),
                    other.toBaseUnit()
            ) == 0;
        }

        // toString override
        @Override
        public String toString() {
            return "Quantity("
                    + value + ", "
                    + unit + ")";
        }
    }

    // Main Method — UC6 Demonstration
    public static void main(String[] args) {

        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        QuantityLength q2 =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCHES);

        QuantityLength result =
                q1.add(q2);

        System.out.println(
                "1 foot + 12 inches = "
                        + result);

        // Yard example
        QuantityLength q3 =
                new QuantityLength(
                        1.0,
                        LengthUnit.YARDS);

        QuantityLength q4 =
                new QuantityLength(
                        3.0,
                        LengthUnit.FEET);

        System.out.println(
                "1 yard + 3 feet = "
                        + q3.add(q4));

        // Zero addition
        QuantityLength zero =
                new QuantityLength(
                        0.0,
                        LengthUnit.INCHES);

        System.out.println(
                "5 feet + 0 inches = "
                        + new QuantityLength(
                        5.0,
                        LengthUnit.FEET)
                        .add(zero));
    }
}