public class patt {
    public static void main(String[] args) {

        int rows = 7;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || i == 3)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("  ");

            for (int j = 0; j < 5; j++) {
                if ((j == 0 || j == 4) && i != 0 ||
                    i == 0 && j > 0 && j < 4 ||
                    i == 3)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("   ");

            for (int j = 0; j < 5; j++) {
                if (j == 0 ||
                    (i == 0 || i == 3) && j < 4 ||
                    j == 4 && i > 0 && i < 3 ||
                    i - j == 2 && i > 3)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("   ");

            for (int j = 0; j < 5; j++) {
                if ((i == 0 || i == 3 || i == 6) ||
                    (j == 0 && i < 3) ||
                    (j == 4 && i > 3))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("   ");

            for (int j = 0; j < 5; j++) {
                if (j == 0 || j == 4 || i == 3)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.print("   ");

            for (int j = 0; j < 5; j++) {
                if ((j == 0 || j == 4) && i != 0 ||
                    i == 0 && j > 0 && j < 4 ||
                    i == 3)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }
    }
}