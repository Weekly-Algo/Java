import java.io.*;
import java.util.*;

public class G4_2110_공유기_설치 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        // 오름차순 정렬
        Arrays.sort(arr);

        int left = 1;
        int right = arr[N - 1] - arr[0];
        int answer = 0;

        // 공유기 사이의 거리 탐색
        while (left <= right) {
            int mid = (left + right) / 2;

            // 첫 번째 집에 공유기 설치
            int count = 1;
            int last = arr[0];

            // 최소 거리 mid를 기준으로 공유기 설치
            for (int i = 1; i < N; i++) {
                if (arr[i] - last >= mid) {
                    count++;
                    last = arr[i];
                }
            }

            if (count >= C) {
                // 설치 가능하므로 더 큰 거리 탐색
                answer = mid;
                left = mid + 1;
            } else {
                // 설치 불가능하므로 더 작은 거리 탐색
                right = mid - 1;
            }
        }

        System.out.println(answer);
    }
}
