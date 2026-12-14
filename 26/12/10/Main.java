import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[][] people = new int[n][2];
        int[][] nextPeople = new int[n][2];

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            people[i][0] = Integer.parseInt(st.nextToken());
            people[i][1] = Integer.parseInt(st.nextToken());
        }

        int stableCount = 0;

        for (int i = 0; i < m; i++) {
            boolean changed = (i == 0);

            for (int j = 0; j < n; j++) {
                int winner = Math.max(people[j][0], people[j][1]);
                int loser = Math.min(people[j][0], people[j][1]);

                if (j == 0) {
                    nextPeople[n - 1][1] = loser;
                    nextPeople[0][0] = winner;
                } else {
                    nextPeople[j - 1][1] = winner;
                    nextPeople[j][0] = loser;
                }

                if (people[j][0] != nextPeople[j][0]) {
                    changed = true;
                }
            }

            if (changed) {
                stableCount = 0;
            } else {
                stableCount++;
            }

            int[][] temp = people;
            people = nextPeople;
            nextPeople = temp;

            if (stableCount == n) {
                int remaining = (m - i - 1) % n;
                m = i + 1 + remaining;
            }
        }

        for (int i = 0; i < n; i++) {
            int min = Math.min(people[i][0], people[i][1]);
            int max = Math.max(people[i][0], people[i][1]);

            bw.write(min + " " + max);
            bw.newLine();
        }

        bw.flush();
        bw.close();
        br.close();
    }
}