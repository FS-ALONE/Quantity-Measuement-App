// UC8: Refactored Design with Standalone LengthUnit Enum
// Single File Implementation

// Standalone Enum (UC8 Requirement)
enum LengthUnit {

    FEET(1.0),                 // Base Unit
    INCHES(1.0 / 12.0),        // 1 inch = 1/12 feet
    YARDS(3.0),                // 1 yard = 3 feet
    CENTIMETERS(1.0 / 30.48);  // 1 cm = 1/30.48 feet

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    // Convert value to base unit (feet)
    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    // Convert value from base unit (feet)
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }
}



// QuantityLength Class (Delegates conversion to LengthUnit)
class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    // Constructor
    public QuantityLength(double value, LengthUnit unit) {

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid numeric value");
        }

        this.value = value;
        this.unit = unit;
    }

    // Convert to another unit (UC5–UC8)
    public QuantityLength convertTo(LengthUnit targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        double baseValue =
                unit.convertToBaseUnit(value);

        double convertedValue =
                targetUnit.convertFromBaseUnit(baseValue);

        return new QuantityLength(
                convertedValue,
                targetUnit
        );
    }

    // Add two quantities with target unit (UC6–UC7–UC8)
    public QuantityLength add(
            QuantityLength other,
            LengthUnit targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Other quantity cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        double baseValue1 =
                unit.convertToBaseUnit(this.value);

        double baseValue2 =
                other.unit.convertToBaseUnit(other.value);

        double sumBase =
                baseValue1 + baseValue2;

        double result =
                targetUnit.convertFromBaseUnit(sumBase);

        return new QuantityLength(
                result,
                targetUnit
        );
    }

    // Equality Check (UC1–UC8)
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null ||
                getClass() != obj.getClass())
            return false;

        QuantityLength other =
                (QuantityLength) obj;

        double base1 =
                unit.convertToBaseUnit(this.value);

        double base2 =
                other.unit.convertToBaseUnit(other.value);

        return Double.compare(base1, base2) == 0;
    }

    // toString Method
    @Override
    public String toString() {

        return "Quantity("
                + value
                + ", "
                + unit
                + ")";
    }
}



// Main Application Class
public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // Equality Test
        QuantityLength q1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.FEET
                );

        QuantityLength q2 =
                new QuantityLength(
                        12.0,
                        LengthUnit.INCHES
                );

        System.out.println(
                "Equality Test: "
                        + q1.equals(q2)
        );



        // Conversion Test
        QuantityLength converted =
                q1.convertTo(
                        LengthUnit.INCHES
                );

        System.out.println(
                "Conversion Test: "
                        + converted
        );



        // Addition Test
        QuantityLength sum =
                q1.add(
                        q2,
                        LengthUnit.FEET
                );

        System.out.println(
                "Addition Test: "
                        + sum
        );



        // Yard Addition
        QuantityLength yard1 =
                new QuantityLength(
                        1.0,
                        LengthUnit.YARDS
                );

        QuantityLength feet1 =
                new QuantityLength(
                        3.0,
                        LengthUnit.FEET
                );

        QuantityLength yardResult =
                yard1.add(
                        feet1,
                        LengthUnit.YARDS
                );

        System.out.println(
                "Yard Addition: "
                        + yardResult
        );



        // CM Conversion Test
        QuantityLength cm =
                new QuantityLength(
                        2.54,
                        LengthUnit.CENTIMETERS
                );

        System.out.println(
                "CM to Inches: "
                        + cm.convertTo(
                        LengthUnit.INCHES
                )
        );



        // Direct Enum Conversion Test
        System.out.println(
                "12 inches to feet: "
                        + LengthUnit.INCHES
                        .convertToBaseUnit(12.0)
        );

    }
}