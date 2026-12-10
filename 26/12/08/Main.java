import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            int[] a = new int[n];
            long[] s = new long[n + 1];
            long[] prefix = new long[n + 1];

            for (int j = 0; j < n; j++) {
                a[j] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(a);

            for (int j = 0; j < n; j++) {
                prefix[j + 1] = prefix[j] + a[j];
            }

            s[1] = 0;

            for (int j = 2; j <= n; j++) {
                long minVal = Long.MAX_VALUE;

                for (int k = 0; k <= n - j; k++) {
                    long maxOfSubList = a[k + j - 1];
                    long sumOfSubList = prefix[k + j] - prefix[k];

                    minVal = Math.min(
                            minVal,
                            (long) maxOfSubList * j - sumOfSubList
                    );
                }

                s[j] = minVal;
            }

            bw.write(String.valueOf(Arrays.stream(s).sum()));
            bw.newLine();
        }

        bw.flush();
        bw.close();
    }
}