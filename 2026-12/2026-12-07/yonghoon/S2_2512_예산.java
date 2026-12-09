import java.io.*;
import java.util.*;

public class S2_2512_예산 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());

        int left = 0;
        int right = 0;

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            right = Math.max(right, arr[i]);
        }

        int M = Integer.parseInt(br.readLine());

        int answer = 0;

        // 이분탐색
        while (left <= right) {
            int mid = (left + right) / 2;

            int sum = 0;

            for (int i = 0; i < N; i++) {
                // 최대예산과 지방 예산중 작은것 채택
                sum += Math.min(arr[i], mid);
            }

            // 합이 사용가능한 예산보다 작으면 더 쓸 수 있으니까 left + 1
            if (sum <= M) {
                answer = mid;
                left = mid + 1;
            } else {
                // 합이 사용가능한 예산보다 크면 더 못쓰니까 right - 1
                right = mid - 1;
            }
        }

        System.out.println(answer);
    }
}