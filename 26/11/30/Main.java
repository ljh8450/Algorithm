import java.util.*;
import java.io.*;

public class Main {
    static int m, n;
    static int[][] graph;
    static boolean[][] visited;

    static int[] dx = new int[]{-1, 0, 1, 0};
    static int[] dy = new int[]{0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        m = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        List<Integer> answer = new ArrayList<>();
        graph = new int[m][n];
        visited = new boolean[m][n];

        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());

            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            for (int x = x1; x < x2; x++) {
                for (int y = y1; y < y2; y++) {
                    graph[y][x] = 1;
                }
            }
        }

        for (int x = 0; x < n; x++) {
            for (int y = 0; y < m; y++) {
                if (visited[y][x] || (graph[y][x] == 1)) continue;
                answer.add(dfs(x, y));
            }
        }

        Collections.sort(answer);

        bw.write(String.valueOf(answer.size()));
        bw.newLine();
        for (int area: answer) {
            bw.write(area + " ");
        }
        bw.flush();
        bw.close();
    }

    public static int dfs(int x, int y) {
        visited[y][x] = true;
        int count = 1;

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (((0 > nx || nx >= n) || (0 > ny || ny >= m))
                    || (graph[ny][nx] == 1)
                    || visited[ny][nx]
            ) continue;

            count += dfs(nx, ny);
        }
        return count;
    }
}
