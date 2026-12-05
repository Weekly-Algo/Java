import java.util.*;
import java.io.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int A = Integer.parseInt(st.nextToken());
		st = new StringTokenizer(br.readLine());

		int[] dp = new int[A];
		dp[0] = Integer.parseInt(st.nextToken());
		int flag = 0;

		for (int i = 1; i < A; i++) {
			int now = Integer.parseInt(st.nextToken());

			if (dp[flag] >= now) {
				int tmp = 0;
				while (tmp <= flag) {
					if (dp[tmp] >= now) {
						dp[tmp] = now;
						break;
					}
					tmp++;
				}
			} else {
				flag++;
				dp[flag] = now;
			}
		}

		System.out.print(++flag);
	}
}