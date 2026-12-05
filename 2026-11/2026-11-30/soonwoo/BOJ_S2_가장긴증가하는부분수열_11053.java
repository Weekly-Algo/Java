import java.io.*;
import java.util.*;

public class BOJ_S2_가장긴증가하는부분수열_11053 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] dp = new int[N];
        Arrays.fill(dp, 1);  // 모든 위치에 대해 자신만 선택하는 경우의 수 1 적립
        
        int maxLen = 0;
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());

            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }

            maxLen = Math.max(maxLen, dp[i]);
        }

        System.out.println(maxLen);
	}
}