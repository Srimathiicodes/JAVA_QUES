import java.util.*;

public class RankCounting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int minRank = Integer.MAX_VALUE;
        int count = 0;

        for (int i = 0; i < n; i++) {
            int rank = sc.nextInt();

            if (rank < minRank) {
                if (i > 0) {
                    count++;
                }

                minRank = rank;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
