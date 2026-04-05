public class FloydWarshallKampus {
    static final int INF = 999;

    static void printMatrix(int[][] dist, char[] v) {
        System.out.print("  ");
        for (char c : v)
            System.out.print(c + "\t");
        System.out.println();

        for (int i = 0; i < dist.length; i++) {
            System.out.print(v[i] + " ");
            for (int j = 0; j < dist.length; j++) {
                System.out.print(dist[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        char[] vertex = {'A', 'B', 'C', 'D', 'E'};

        int[][] dist = {
            {0,   4,   2,   INF, INF},
            {4,   0,   1,   5,   INF},
            {2,   1,   0,   8,   10},
            {INF, 5,   8,   0,   2},
            {INF, INF, 10,  2,   0}
        };

        int n = dist.length;

        System.out.println("Matriks awal:");
        printMatrix(dist, vertex);

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("Matriks jarak terpendek:");
        printMatrix(dist, vertex);
    }
}
