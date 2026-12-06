
import java.util.*;

class DistanceVectorRouting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int cost[][] = new int[n][n];
        int dist[][] = new int[n][n];

        System.out.println("Enter cost matrix (999 for no link):");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = sc.nextInt();
                dist[i][j] = cost[i][j];
            }
        }

        boolean changed = true;

        while (changed) {
            changed = false;

            int next[][] = new int[n][n];

            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    next[i][j] = dist[i][j];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int k = 0; k < n; k++) {
                        if (cost[i][k] != 999 && dist[k][j] != 999 &&
                            cost[i][k] + dist[k][j] < next[i][j]) {

                            next[i][j] = cost[i][k] + dist[k][j];
                            changed = true;
                        }
                    }
                }
            }

            dist = next;
        }

        System.out.println("Final Distance Vector Table:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(dist[i][j] + "\t");

            System.out.println();
        }

        sc.close();
    }
}