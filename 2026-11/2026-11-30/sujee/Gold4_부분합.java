import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Gold4_부분합 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        // 입력 완료

        int ans = Integer.MAX_VALUE; // 가장 짧은 길이 (아직 못 찾았으면 MAX)
        int sum = 0;                 // 현재 구간의 합
        int start = 0;               // 구간의 시작

        for(int end = 0; end < n; end++) {
            sum += arr[end]; // 구간 끝을 늘려서 수를 하나 더 포함

            // 합이 s 이상이면, 길이를 기록하고 시작을 당겨서 구간을 줄여봄
            while(sum >= s) {
                ans = Math.min(ans, end - start + 1);
                sum -= arr[start];
                start++;
            }
        }

        if(ans == Integer.MAX_VALUE) System.out.println(0);
        else System.out.println(ans);
    }
}