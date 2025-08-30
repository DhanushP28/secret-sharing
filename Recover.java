package shamir;

public class Recover {

    // Method to reconstruct the secret using Lagrange interpolation at x = 0
    public int reconstructSecret(int[][] shares) {
        int secret = 0;

        for (int i = 0; i < shares.length; i++) {
            int xi = shares[i][0];
            int yi = shares[i][1];

            double li = 1;
            for (int j = 0; j < shares.length; j++) {
                if (i != j) {
                    int xj = shares[j][0];
                    li *= (0 - xj) / (double)(xi - xj);
                }
            }
            secret += yi * li;
        }

        return (int)Math.round(secret); // return rounded integer
    }
}
