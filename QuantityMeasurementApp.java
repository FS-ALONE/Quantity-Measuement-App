public class QuantityMeasurementApp {

    // Enum with conversion factors (base unit = FEET)
    enum LengthUnit {

        FEET(1.0),

        // 1 inch = 1/12 feet
        INCHES(1.0 / 12.0),

        // 1 yard = 3 feet
        YARDS(3.0),

        // 1 cm = 0.393701 inch → convert inch to feet
        CENTIMETERS(0.393701 / 12.0);

        private final double conversionFactor;

        LengthUnit(double factor) {
            this.conversionFactor = factor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Generic Quantity Class
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value,
                              LengthUnit unit) {

            if (unit == null) {
                throw new IllegalArgumentException(
                        "Unit cannot be null");
            }

            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                        "Invalid numeric value");
            }

            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (feet)
        private double toBaseUnit() {
            return value *
                   unit.getConversionFactor();
        }

        // Instance conversion method
        public QuantityLength convertTo(
                LengthUnit targetUnit) {

            if (targetUnit == null) {
                throw new IllegalArgumentException(
                        "Target unit cannot be null");
            }

            double baseValue = toBaseUnit();

            double convertedValue =
                    baseValue /
                    targetUnit.getConversionFactor();

            return new QuantityLength(
                    convertedValue,
                    targetUnit
            );
        }

        // Static conversion method (UC5 main feature)
        public static double convert(
                double value,
                LengthUnit sourceUnit,
                LengthUnit targetUnit) {

            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(
                        "Invalid numeric value");
            }

            if (sourceUnit == null ||
                targetUnit == null) {

                throw new IllegalArgumentException(
                        "Units cannot be null");
            }

            // Normalize to base unit
            double baseValue =
                    value *
                    sourceUnit.getConversionFactor();

            // Convert to target unit
            return baseValue /
                   targetUnit.getConversionFactor();
        }

        // Equality check (same as UC4)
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
            return value + " " + unit;
        }
    }

    // Demonstration Methods (Method Overloading)

    // Method 1
    public static void demonstrateLengthConversion(
            double value,
            LengthUnit from,
            LengthUnit to) {

        double result =
                QuantityLength.convert(
                        value, from, to);

        System.out.println(
                "convert(" + value + ", "
                        + from + ", "
                        + to + ") = "
                        + result);
    }

    // Method 2 (Overloaded)
    public static void demonstrateLengthConversion(
            QuantityLength length,
            LengthUnit to) {

        QuantityLength converted =
                length.convertTo(to);

        System.out.println(
                length + " -> " + converted);
    }

    // Equality demo
    public static void demonstrateLengthEquality(
            QuantityLength q1,
            QuantityLength q2) {

        System.out.println(
                q1 + " == " + q2 + " : "
                        + q1.equals(q2));
    }

    // Main method
    public static void main(String[] args) {

        // Basic conversions
        demonstrateLengthConversion(
                1.0,
                LengthUnit.FEET,
                LengthUnit.INCHES);

        demonstrateLengthConversion(
                3.0,
                LengthUnit.YARDS,
                LengthUnit.FEET);

        demonstrateLengthConversion(
                36.0,
                LengthUnit.INCHES,
                LengthUnit.YARDS);

        demonstrateLengthConversion(
                1.0,
                LengthUnit.CENTIMETERS,
                LengthUnit.INCHES);

        // Instance conversion
        QuantityLength length =
                new QuantityLength(
                        1.0,
                        LengthUnit.YARDS);

        demonstrateLengthConversion(
                length,
                LengthUnit.FEET);

        // Equality check
        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET);

        QuantityLength q2 =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCHES);

        demonstrateLengthEquality(q1, q2);
    }
}