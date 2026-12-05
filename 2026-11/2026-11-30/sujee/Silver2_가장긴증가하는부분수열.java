import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Silver2_가장긴증가하는부분수열 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        // 입력 저장 끝!

        int[] dp = new int[n];
        int ans = 0; // 정답 저장할거!

        for (int i = 0; i < n; i++) {
            dp[i] = 1; // 나 포함이니까 기본길이 1

            for (int j = 0; j < i; j++) { // 하나씩 다 돌면서 확인!
                if (arr[j] < arr[i]) { // 만약 지금 값보다 더 작은 값이면...
                    dp[i] = Math.max(dp[i], dp[j] + 1); // 그 dp 값에 +1 처리
                }
            }
            ans = Math.max(dp[i], ans);
        }
    }
}
