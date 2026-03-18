 import java.math.BigDecimal;

    public class TaxCalculation {
        static double netPriceAnto;
        static double vatRateAnto;
        static double grossPriceAnto;
        static double totalGrossAnto;
        static double totalNetAnto;

        public static void main(String[] args) {

            // ---- PART 1: Using double ----
            System.out.println("===== USING DOUBLE =====");

            netPriceAnto = 9.99;
            vatRateAnto = 1.23;

            // Calculate gross price (net + 23% VAT)
            grossPriceAnto = netPriceAnto * vatRateAnto;
            System.out.println("Gross price (1 item): " + grossPriceAnto);

            // Multiply by 10,000
            totalGrossAnto = grossPriceAnto * 10000;
            System.out.println("Total gross (10,000 items): " + totalGrossAnto);

            // Calculate back to net (excluding VAT)
            totalNetAnto = totalGrossAnto / vatRateAnto;
            System.out.println("Total net (excluding VAT): " + totalNetAnto);

            // ---- PART 2: Using BigDecimal ----
            System.out.println("\n===== USING BIGDECIMAL =====");

            BigDecimal netPriceBDAnto = new BigDecimal("9.99");
            BigDecimal vatRateBDAnto = new BigDecimal("1.23");
            BigDecimal quantityBDAnto = new BigDecimal("10000");

            // Calculate gross price
            BigDecimal grossPriceBDAnto = netPriceBDAnto.multiply(vatRateBDAnto);
            System.out.println("Gross price (1 item): " + grossPriceBDAnto);

            // Multiply by 10,000
            BigDecimal totalGrossBDAnto = grossPriceBDAnto.multiply(quantityBDAnto);
            System.out.println("Total gross (10,000 items): " + totalGrossBDAnto);

            // Calculate back to net (excluding VAT)
            BigDecimal totalNetBDAnto = totalGrossBDAnto.divide(
                    vatRateBDAnto, 10, java.math.RoundingMode.HALF_UP);
            System.out.println("Total net (excluding VAT): " + totalNetBDAnto);

            // ---- COMPARISON ----
            System.out.println("\n===== COMPARISON =====");
            System.out.println("Double result:     " + totalNetAnto);
            System.out.println("BigDecimal result: " + totalNetBDAnto);
        }
    }

