import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());
		int S = Integer.parseInt(st.nextToken());
		int sum = 0;
		int[] arr = new int[N + 1];
		int tail = 1;
		int min = N;

		st = new StringTokenizer(br.readLine());

		for (int i = 1; i <= N; i++)
			arr[i] = Integer.parseInt(st.nextToken());

		boolean check = false;

		for (int i = 1; i <= N; i++) {
			sum += arr[i];
			while (sum >= S) {
				min = Math.min(min, i - tail+1);
				check = true;
				sum -= arr[tail];
				tail++;
			}
		}
		if(!check) min = 0;

		System.out.println(min);

	}
}