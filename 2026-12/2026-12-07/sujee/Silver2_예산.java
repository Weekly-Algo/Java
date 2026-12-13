import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Silver2_예산 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine()); // n = 지방의 수

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] requests = new int[n]; // 지방의 예산 요청 저장
        for(int i = 0; i < n; i++) {
            requests[i] = Integer.parseInt(st.nextToken());
        }

        int m = Integer.parseInt(br.readLine()); // 국가 예산의 총액

        Arrays.sort(requests); // 지방의 예산 요청을 오름차순으로 정렬!

        // 1. 모든 예산이 배정될 수 있는 경우
        int sum = 0;
        for(int k : requests) sum += k;
        if(sum <= m) {
            System.out.println(requests[n-1]);
            return;
        }

        // 2. 상한액 배정이 필요한 경우
        int left = 0;
        int right = requests[n-1];
        int answer = 0; // 가능한 상한액 중 최댓값 저장

        while(left <= right) {
            int limit = (left + right) / 2;
            sum = 0;
            for(int k : requests) {
                if(k < limit) sum += k;
                else sum += limit;
            }
            if(sum <= m) {          // 가능 → 저장하고 더 크게
                answer = limit;
                left = limit + 1;
            } else {                // 불가능 → 더 작게
                right = limit - 1;
            }
        }

        System.out.println(answer);
    }
}
