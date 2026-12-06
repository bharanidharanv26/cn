
import java.util.*;

class LinkState {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of routers: ");
        int n = sc.nextInt();

        int cost[][] = new int[n][n];

        System.out.println("Enter cost matrix (999 for no link):");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                cost[i][j] = sc.nextInt();
        }

        System.out.print("Enter source: ");
        int src = sc.nextInt();

        int dist[] = new int[n];
        boolean visited[] = new boolean[n];

        Arrays.fill(dist, 999);
        dist[src] = 0;

        for (int k = 0; k < n; k++) {
            int u = -1;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && (u == -1 || dist[i] < dist[u]))
                    u = i;
            }

            visited[u] = true;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && cost[u][i] != 999 &&
                    dist[u] + cost[u][i] < dist[i])
                    dist[i] = dist[u] + cost[u][i];
            }
        }

        System.out.println("Shortest distances:");

        for (int i = 0; i < n; i++)
            System.out.println(src + " -> " + i + " = " + dist[i]);

        sc.close();
    }
}