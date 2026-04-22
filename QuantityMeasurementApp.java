public class QuantityMeasurementApp {

    // Enum (same as UC6)
    enum LengthUnit {

        FEET(1.0),

        INCHES(1.0 / 12.0),

        YARDS(3.0),

        CENTIMETERS(0.393701 / 12.0);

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

        // UC6 — Addition (result in first unit)
        public QuantityLength add(
                QuantityLength other) {

            if (other == null)
                throw new IllegalArgumentException(
                        "Second quantity cannot be null");

            double baseSum =
                    this.toBaseUnit() +
                    other.toBaseUnit();

            double resultValue =
                    baseSum /
                    this.unit.getConversionFactor();

            return new QuantityLength(
                    resultValue,
                    this.unit);
        }

        // UC7 — Addition with target unit
        public QuantityLength add(
                QuantityLength other,
                LengthUnit targetUnit) {

            if (other == null)
                throw new IllegalArgumentException(
                        "Second quantity cannot be null");

            if (targetUnit == null)
                throw new IllegalArgumentException(
                        "Target unit cannot be null");

            // Convert both to base unit
            double baseSum =
                    this.toBaseUnit() +
                    other.toBaseUnit();

            // Convert to target unit
            double resultValue =
                    baseSum /
                    targetUnit.getConversionFactor();

            return new QuantityLength(
                    resultValue,
                    targetUnit);
        }

        // Equality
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

        // toString
        @Override
        public String toString() {
            return "Quantity("
                    + value + ", "
                    + unit + ")";
        }
    }

    // Main Method — UC7 Demo
    public static void main(String[] args) {

        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        QuantityLength q2 =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCHES);

        // UC6 behavior
        System.out.println(
                "Default Unit Add: "
                        + q1.add(q2));

        // UC7 behavior — explicit unit
        System.out.println(
                "Result in FEET: "
                        + q1.add(q2,
                        LengthUnit.FEET));

        System.out.println(
                "Result in INCHES: "
                        + q1.add(q2,
                        LengthUnit.INCHES));

        System.out.println(
                "Result in YARDS: "
                        + q1.add(q2,
                        LengthUnit.YARDS));

        // Centimeter example
        QuantityLength cm =
                new QuantityLength(
                        2.54,
                        LengthUnit.CENTIMETERS);

        QuantityLength inch =
                new QuantityLength(
                        1.0,
                        LengthUnit.INCHES);

        System.out.println(
                "CM result: "
                        + cm.add(inch,
                        LengthUnit.CENTIMETERS));
    }
}