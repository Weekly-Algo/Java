import java.io.*;
import java.util.*;

public class BOJ_G5_기타레슨_2343 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		
		int[] less = new int[N];
		
		int sumAll = 0;   // 총 영상 시간(분)
		int maxLess = 0;  // 가장 긴 영상(분)
		
		for (int i = 0; i < N; i++) {
			less[i] = Integer.parseInt(st.nextToken());
			
			sumAll += less[i];
			maxLess = Math.max(maxLess, less[i]);
		}
		
		int left = maxLess;  // 블루레이 최소 크기: 가장 긴 강의 하나는 반드시 담을 수 있어야 함
		int right = sumAll;  // 블루레이 최대 크기: 모든 강의를 한 장에 담는 경우
		
		int ans = sumAll;    // 가능한 블루레이 크기의 초기 최댓값
		
		while (left <= right) {
			int mid = (left + right) / 2;
			
			int cnt = 1;
			int sum = 0;
			
			for (int i = 0; i < N; i++) {
				if (sum + less[i] > mid) {
					cnt++;
					sum = less[i];
				}else {
					sum += less[i];
				}
			}
			
			if (cnt <= M) {
				ans = mid;
				right = mid - 1;  // 더 적은 용량도 가능한지 확인
			}else {
				left = mid + 1;   // 현재 용량으론 부족하므로 더 큰 용량으로 탐색
			}
		}
		
		System.out.println(ans);
	}
}
