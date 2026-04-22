public class QuantityMeasurementApp {

    // Inner class Feet
    static class Feet {

        // Private final value
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Override equals method
        @Override
        public boolean equals(Object obj) {

            // Same reference check
            if (this == obj)
                return true;

            // Null and type check
            if (obj == null || getClass() != obj.getClass())
                return false;

            // Cast to Feet
            Feet other = (Feet) obj;

            // Compare double values
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // Main method
    public static void main(String[] args) {

        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        boolean result = feet1.equals(feet2);

        System.out.println("Equal (" + result + ")");
    }
}