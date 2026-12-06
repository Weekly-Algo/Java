import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());
		
		int[] houses = new int[N];
		for(int i = 0 ; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			houses[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(houses);
		
		long min = 1;
		long max = houses[N-1];// 아 집 좌표 0부터 시작이 되네,,,, 문제를 잘 읽읍시다...
		long ans = 0;
		
		while(min <= max) {
			long mid = (max+min)/2;
			int cnt = 1;
			int flag = 0;
			
			for(int i = 0 ; i < N; i++) {
				if(houses[i] - houses[flag] >= mid) {
					cnt ++;
					flag = i;
				}
			}
			
			if(cnt >= C) {
				ans = mid;
				min = mid+1;
			}
			else if(cnt < C) max = mid-1;
		}
		
		System.out.println(ans);
		
	}
}