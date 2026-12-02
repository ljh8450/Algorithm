import java.util.*;
import java.io.*;

public class Main {
    static int n;
    static int m;

    public static void main(String[] args) throws IOException {
        int answer = 0;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        List<Tree> trees = new ArrayList<>();
        List<Integer> people = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int start = Integer.parseInt(st.nextToken());
            int end = Integer.parseInt(st.nextToken());
            trees.add(new Tree(start, end));
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());

            int position = Integer.parseInt(st.nextToken());
            people.add(position);
        }

        Collections.sort(people);

        for (Tree tree : trees) {
            int start = tree.start;
            int end = tree.end;

            int min = Math.min(start, end);
            int max = Math.max(start, end);

            boolean checked = true;
            boolean right = start < end;

            for (int i = 0; i < m; i++) {
                int person = people.get(right ? i : m - 1 - i);

                if (person <= min || person >= max) continue;

                if (checked) {
                    answer += Math.abs((long) person - start);
                } else {
                    start = person;
                }

                checked = !checked;
            }
        }

        System.out.println(answer);
    }

    public static class Tree {
        int start;
        int end;

        Tree(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
}