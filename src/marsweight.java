public class marsweight {
        static float earthWeightAnto;
        static float marsGravityAnto;
        static double marsWeightAnto;
        static int marsWeightIntAnto;
        static char marsWeightCharAnto;
        static int mathResultAnto;
        static String name;

        public static void main(String[] args) {

            name = "Anto";
            earthWeightAnto = 75.0f;
            marsGravityAnto = 0.38f;

            // Calculate Mars weight as double
            marsWeightAnto = (double) earthWeightAnto * marsGravityAnto;
            System.out.printf("Mars weight (double, 4 decimal places): %.4f%n", marsWeightAnto);

            // Cast double to int
            marsWeightIntAnto = (int) marsWeightAnto;
            System.out.println("Mars weight cast to int: " + marsWeightIntAnto);

            // Cast int to char
            marsWeightCharAnto = (char) marsWeightIntAnto;
            System.out.println("Mars weight cast to char: " + marsWeightCharAnto);

            // Math operation on char, assign to new int
            mathResultAnto = marsWeightCharAnto + 10;
            System.out.println("Char value + 10 (assigned to int): " + mathResultAnto);
        }
    }

