package shamir;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Shamir's Secret Sharing - Recovery Program");
        System.out.print("Enter number of shares to use: ");
        int n = sc.nextInt();

        int[][] shares = new int[n][2];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter x for share " + (i + 1) + ": ");
            shares[i][0] = sc.nextInt();
            System.out.print("Enter y for share " + (i + 1) + ": ");
            shares[i][1] = sc.nextInt();
        }

        Recover recover = new Recover();
        int secret = recover.reconstructSecret(shares);

        System.out.println("✅ Reconstructed Secret: " + secret);
    }
}

