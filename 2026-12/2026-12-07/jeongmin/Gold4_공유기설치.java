import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 집의 개수
        int c = Integer.parseInt(st.nextToken()); // 설치할 공유기의 개수

        int[] home = new int[n];
        for (int i = 0; i < n; i++) {
            home[i] = Integer.parseInt(br.readLine()); // 각 집의 좌표 입력
        }

        
        Arrays.sort(home);

        // 이분 탐색 범위 설정: 가능한 최소 거리(left) ~ 최대 거리(right)
        int left = 1;
        int right = home[n - 1] - home[0];
        int ans = 0; 

        while (left <= right) {
           
            int mid = left + (right - left) / 2;

            
            int count = 1;
            int lastInstalled = home[0];

            // 현재 거리(mid) 이상 떨어져 있는 집마다 공유기 설치
            for (int i = 1; i < n; i++) {
                if (home[i] - lastInstalled >= mid) {
                    count++;
                    lastInstalled = home[i];
                }
            }

            // 목표 공유기 개수 이상 설치 가능하면 거리를 더 늘리기
            if (count >= c) {
                ans = mid;
                left = mid + 1;
            } else {
                // c개를 설치할 수 없다면 최소 거리를 줄이기
                right = mid - 1;
            }
        }

        System.out.println(ans);
    }
}