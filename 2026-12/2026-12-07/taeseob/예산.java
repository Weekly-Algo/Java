import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		
		st = new StringTokenizer(br.readLine());
		int[] arr = new int[N];
		long sum = 0;
		long max = 0;
		
		for(int i = 0 ; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			sum += arr[i];
			max = Math.max(max, arr[i]);
		}
		
		st = new StringTokenizer(br.readLine());
		int M = Integer.parseInt(st.nextToken());
		
		long min = 1;
		long ans = 0;
		
		if(sum <= M) ans = max;

		long mid = (max+min)/2;
		
		while(min <= max) {
			
			sum = 0;
			mid = (max+min)/2;
			
			for(int i = 0 ; i < N; i++) {
				if(arr[i] > mid) sum += mid;
				else sum += arr[i];
			}

			if (sum > M) max = mid-1;
			else if(sum < M) min = mid+1;
			else {
				ans = mid;
				break;
			}
			
			if(sum <= M) ans = Math.max(ans, mid);
			
		}
		System.out.println(ans);
	}
}