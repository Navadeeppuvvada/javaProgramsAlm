public class Program08 {
    public static void main(String[] args) {
        int[][] sales = {
            {100, 200, 150, 300},
            {250, 100, 400, 200},
            {300, 350, 100, 150}
        };
        int products = sales.length;
        int months = sales[0].length;

        for (int i = 0; i < products; i++) {
            int productTotal = 0;
            for (int j = 0; j < months; j++) {
                productTotal += sales[i][j];
            }
            System.out.println("Total sales of product " + (i + 1) + ": " + productTotal);
        }

        for (int j = 0; j < months; j++) {
            int monthTotal = 0;
            for (int i = 0; i < products; i++) {
                monthTotal += sales[i][j];
            }
            System.out.println("Total sales in month " + (j + 1) + ": " + monthTotal);
        }
    }
}
