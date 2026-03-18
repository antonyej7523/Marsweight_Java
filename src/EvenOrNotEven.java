public class EvenOrNotEven {
        static int randomNumberAnto;
        static int moduloResultAnto;

        public static void main(String[] args) {

            // Generate random number between 1 and 100
            randomNumberAnto = (int) (Math.random() * 100) + 1;
            System.out.println("Generated random number: " + randomNumberAnto);

            // Check even or odd using modulo
            moduloResultAnto = randomNumberAnto % 2;

            if (moduloResultAnto == 0) {
                System.out.println("Modulo result: " + moduloResultAnto + " → The number is EVEN");
            } else {
                System.out.println("Modulo result: " + moduloResultAnto + " → The number is ODD");
            }
        }
    }

