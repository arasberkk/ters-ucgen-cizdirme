import java.util.Scanner;

public class ters_ucgen_cizimi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Basamak sayısı ;");
        int n  = input.nextInt();


        for(int i = n;  i >= 1; i--) {

            for (int j = 1; j <= n; j++) {
                System.out.print(" ");
            }

            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        input.close();
    }
}
