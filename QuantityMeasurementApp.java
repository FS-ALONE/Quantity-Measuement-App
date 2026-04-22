public class QuantityMeasurementApp {

    // Updated Enum with new units
    enum LengthUnit {

        // Base unit chosen: FEET
        FEET(1.0),

        // 1 inch = 1/12 feet
        INCH(1.0 / 12.0),

        // 1 yard = 3 feet
        YARD(3.0),

        // 1 cm = 0.393701 inch
        // Convert inch → feet
        // 0.393701 / 12 feet
        CENTIMETER(0.393701 / 12.0);

        private final double conversionFactor;

        LengthUnit(double factor) {
            this.conversionFactor = factor;
        }

        public double getConversionFactor() {
            return conversionFactor;
        }
    }

    // Generic Quantity Class (same as UC3)
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value,
                              LengthUnit unit) {

            if (unit == null) {
                throw new IllegalArgumentException(
                        "Unit cannot be null");
            }

            this.value = value;
            this.unit = unit;
        }

        // Convert everything to feet
        private double toBaseUnit() {

            return value *
                   unit.getConversionFactor();
        }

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
    }

    // Demo main method
    public static void main(String[] args) {

        // 1 yard = 3 feet
        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.YARD
                );

        QuantityLength q2 =
                new QuantityLength(
                        3.0,
                        LengthUnit.FEET
                );

        System.out.println(
                "1 yard == 3 feet : "
                        + q1.equals(q2)
        );

        // 1 yard = 36 inches
        QuantityLength q3 =
                new QuantityLength(
                        36.0,
                        LengthUnit.INCH
                );

        System.out.println(
                "1 yard == 36 inches : "
                        + q1.equals(q3)
        );

        // Centimeter check
        QuantityLength q4 =
                new QuantityLength(
                        1.0,
                        LengthUnit.CENTIMETER
                );

        QuantityLength q5 =
                new QuantityLength(
                        0.393701,
                        LengthUnit.INCH
                );

        System.out.println(
                "1 cm == 0.393701 inch : "
                        + q4.equals(q5)
        );
    }
}