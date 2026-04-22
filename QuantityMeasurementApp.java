public class QuantityMeasurementApp {

    // Feet class (same as UC1)
    static class Feet {

        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            // Same reference
            if (this == obj)
                return true;

            // Null and type check
            if (obj == null || getClass() != obj.getClass())
                return false;

            Feet other = (Feet) obj;

            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Inches class (NEW in UC2)
    static class Inches {

        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {

            // Same reference
            if (this == obj)
                return true;

            // Null and type check
            if (obj == null || getClass() != obj.getClass())
                return false;

            Inches other = (Inches) obj;

            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Method to check Feet equality
    public static boolean checkFeetEquality(double val1, double val2) {

        Feet f1 = new Feet(val1);
        Feet f2 = new Feet(val2);

        return f1.equals(f2);
    }

    // Method to check Inches equality
    public static boolean checkInchesEquality(double val1, double val2) {

        Inches i1 = new Inches(val1);
        Inches i2 = new Inches(val2);

        return i1.equals(i2);
    }

    // Main method
    public static void main(String[] args) {

        // Feet comparison
        boolean feetResult =
                checkFeetEquality(1.0, 1.0);

        System.out.println("Feet Equal (" +
                feetResult + ")");

        // Inches comparison
        boolean inchResult =
                checkInchesEquality(1.0, 1.0);

        System.out.println("Inches Equal (" +
                inchResult + ")");
    }
}