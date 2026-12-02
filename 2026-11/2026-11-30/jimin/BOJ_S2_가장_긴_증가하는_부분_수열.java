import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_S2_가장_긴_증가하는_부분_수열 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        int[] dp = new int[N]; //각 위치에서 만들 수 있는 가장 긴 증가 부분 수열의 길이
 
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            dp[i] = 1; //dp 배열 초기화
            
        }

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < i; j++) { //현재 숫자보다 앞의 숫자들 확인
                if(arr[j] < arr[i]) { //이전 숫자가 현재 숫자보다 작다면
                    dp[i] = Math.max(dp[i], dp[j] + 1); //기존 길이와 이전 수열에 현재 숫자를 추가한 길이 비교
                }
            }
        }

        int answer = 0;
        for(int i = 0; i < N; i++) {
            answer = Math.max(answer, dp[i]);
        }

        System.out.println(answer);
    }
}