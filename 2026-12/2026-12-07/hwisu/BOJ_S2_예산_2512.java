import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        // 예산
        int[] arr = new int[n];
        int max = 0;
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, arr[i]);
        }
        
        int m = Integer.parseInt(br.readLine());
        
        // 상한 이분탐색
        int left = 1;
        int right = max;
        int answer = 0;
        
        while (left <= right) {
            int mid = (left + right) / 2;
            
            // 상한액을 mid로 했을때 총 배정액
            long sum = 0;
            for (int i=0; i<n; i++) {
                sum += Math.min(arr[i], mid);
            } // for
            
            // 예산 안이면 기록, 상한액올리기
            if (sum <= m) {
                answer = mid;
                left = mid + 1;
            }
            // 예산 초과면 상한액따운
            else {
                right = mid - 1;
            }
        } // while
        
        System.out.println(answer);
        
    } // main
}