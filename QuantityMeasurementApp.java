// UC9: Weight Measurement Equality, Conversion, Addition
// Single Combined Code

import java.util.Objects;

// =============================
// WeightUnit ENUM (Standalone)
// =============================
enum WeightUnit {

    KILOGRAM(1.0),        // Base Unit
    GRAM(0.001),          // 1 g = 0.001 kg
    POUND(0.453592);      // 1 lb ≈ 0.453592 kg

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }

    // Convert value to base unit (Kilogram)
    public double convertToBaseUnit(double value) {
        return value * conversionFactor;
    }

    // Convert from base unit (Kilogram) to this unit
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }
}


// =====================================
// QuantityWeight CLASS
// =====================================
class QuantityWeight {

    private final double value;
    private final WeightUnit unit;

    private static final double EPSILON = 1e-6;

    // Constructor
    public QuantityWeight(double value, WeightUnit unit) {

        if (unit == null)
            throw new IllegalArgumentException("Unit cannot be null");

        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Invalid numeric value");

        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public WeightUnit getUnit() {
        return unit;
    }

    // =============================
    // Equality Comparison
    // =============================
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        QuantityWeight other = (QuantityWeight) obj;

        double thisBase =
                this.unit.convertToBaseUnit(this.value);

        double otherBase =
                other.unit.convertToBaseUnit(other.value);

        return Math.abs(thisBase - otherBase) < EPSILON;
    }

    @Override
    public int hashCode() {

        double baseValue =
                unit.convertToBaseUnit(value);

        return Objects.hash(baseValue);
    }

    // =============================
    // Conversion Method
    // =============================
    public QuantityWeight convertTo(WeightUnit targetUnit) {

        if (targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        double baseValue =
                unit.convertToBaseUnit(value);

        double convertedValue =
                targetUnit.convertFromBaseUnit(baseValue);

        return new QuantityWeight(convertedValue, targetUnit);
    }

    // =============================
    // Addition (Implicit Target Unit)
    // Result in First Operand Unit
    // =============================
    public QuantityWeight add(QuantityWeight other) {

        return add(other, this.unit);
    }

    // =============================
    // Addition (Explicit Target Unit)
    // =============================
    public QuantityWeight add(
            QuantityWeight other,
            WeightUnit targetUnit) {

        if (other == null)
            throw new IllegalArgumentException("Second operand cannot be null");

        if (targetUnit == null)
            throw new IllegalArgumentException("Target unit cannot be null");

        double thisBase =
                this.unit.convertToBaseUnit(this.value);

        double otherBase =
                other.unit.convertToBaseUnit(other.value);

        double sumBase =
                thisBase + otherBase;

        double resultValue =
                targetUnit.convertFromBaseUnit(sumBase);

        return new QuantityWeight(resultValue, targetUnit);
    }

    @Override
    public String toString() {

        return "Quantity(" +
                value +
                ", " +
                unit +
                ")";
    }
}


// =====================================
// QuantityMeasurementApp (Demo)
// =====================================
public class QuantityMeasurementApp {

    public static void main(String[] args) {

        QuantityWeight w1 =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight w2 =
                new QuantityWeight(1000.0, WeightUnit.GRAM);

        QuantityWeight w3 =
                new QuantityWeight(2.20462, WeightUnit.POUND);

        // =============================
        // Equality Tests
        // =============================

        System.out.println(
                w1.equals(w2)); // true

        System.out.println(
                w1.equals(w3)); // true (approx)


        // =============================
        // Conversion Tests
        // =============================

        System.out.println(
                w1.convertTo(WeightUnit.GRAM));

        System.out.println(
                w2.convertTo(WeightUnit.POUND));


        // =============================
        // Addition Tests
        // =============================

        // Implicit target unit
        System.out.println(
                w1.add(w2));

        // Explicit target unit
        System.out.println(
                w1.add(w2, WeightUnit.GRAM));

        System.out.println(
                w3.add(w1, WeightUnit.POUND));


        // =============================
        // Edge Cases
        // =============================

        QuantityWeight zero =
                new QuantityWeight(0.0, WeightUnit.GRAM);

        System.out.println(
                w1.add(zero));


        QuantityWeight negative =
                new QuantityWeight(-2000.0, WeightUnit.GRAM);

        System.out.println(
                w1.add(negative));

    }
}