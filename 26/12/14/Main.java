import java.util.*;
import java.io.*;

public class Main {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            long answer = 0;

            if (n == 1) answer = 1L;
            else answer = pow(n - 2);

            bw.write(answer + "\n");
        }

        bw.flush();
        bw.close();
    }

    static long pow(long n) {
        if (n == 0) return 1L;

        long half = pow(n / 2);

        if (n % 2 == 0) {
            return (half * half) % MOD;
        } else {
            return (half * half * 2) % MOD;
        }
    }
}