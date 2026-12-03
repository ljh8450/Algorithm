import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        String a = st.nextToken();

        st = new StringTokenizer(br.readLine());
        String b = st.nextToken();

        int answer = 0;

        int aSum = 0;
        int n = a.length();

        int[] aPrefix = new int[n + 1];
        int[] prefixMin = new int[n + 1];
        int[] suffixMin = new int[n + 1];

        int bSum = 0;
        int bMin = 0;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == '(') aSum++;
            else aSum--;

            aPrefix[i + 1] = aSum;

            prefixMin[i + 1] = Math.min(prefixMin[i], aSum);
        }

        for (int i = 0; i < b.length(); i++) {
            if (b.charAt(i) == '(') bSum++;
            else bSum--;

            bMin = Math.min(bMin, bSum);
        }

        suffixMin[n] = aPrefix[n];

        for (int i = n - 1; i >= 0; i--) {
            suffixMin[i] = Math.min(aPrefix[i], suffixMin[i + 1]);
        }

        if (aSum + bSum == 0) {
            for (int i = 1; i < n; i++) {
                if (prefixMin[i] >= 0
                        && aPrefix[i] + bMin >= 0
                        && suffixMin[i + 1] + bSum >= 0) {
                    answer = 1;
                    break;
                }

            }
        }

        bw.write(String.valueOf(answer));

        bw.flush();
        bw.close();
    }
}
