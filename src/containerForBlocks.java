public class containerForBlocks {
        static int amountOfBricksAnto;
        static int containerCapacityAnto;
        static int fullContainersAnto;
        static int totalContainersAnto;
        static int remainingBricksAnto;

        public static void main(String[] args) {

            // Odd number between 50-100
            amountOfBricksAnto = 73;
            System.out.println("Amount of Lego bricks: " + amountOfBricksAnto);

            // Even number between 5-10
            containerCapacityAnto = 8;
            System.out.println("Container capacity: " + containerCapacityAnto);

            // How many FULL containers
            fullContainersAnto = amountOfBricksAnto / containerCapacityAnto;
            System.out.println("Full containers: " + fullContainersAnto);

            // How many containers IN TOTAL (full + not full)
            remainingBricksAnto = amountOfBricksAnto % containerCapacityAnto;
            if (remainingBricksAnto > 0) {
                totalContainersAnto = fullContainersAnto + 1;
            } else {
                totalContainersAnto = fullContainersAnto;
            }
            System.out.println("Total containers (full + not full): " + totalContainersAnto);

            // How many bricks in the NOT full container
            System.out.println("Bricks in the not full container: " + remainingBricksAnto);
        }
    }

