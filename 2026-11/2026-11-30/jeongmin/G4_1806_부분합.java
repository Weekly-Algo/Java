import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); //수열 길이
        int s = Integer.parseInt(st.nextToken()); //부분합

        int[] list = new int[n];
        int index = 0;
        while (index < n) {
            if (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                continue;
            }
            list[index++] = Integer.parseInt(st.nextToken()); //수열 채우기
        }

        int left = 0;
        int right = 0;
        long sum = 0;
        int min = Integer.MAX_VALUE;

        while (true) {
            if (sum >= s) {
                min = Math.min(min, right - left);
                sum -= list[left++];
            } else if (right == n) {
                break;
            } else {
                sum += list[right++];
            }
        }

        sb.append(min == Integer.MAX_VALUE ? 0 : min);
        System.out.println(sb);
    }
}