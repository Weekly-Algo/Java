import java.util.*;
import java.io.*;

public class Main {
	static int ans = 0;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());

		int[] arr = new int[N];
		boolean[] visited = new boolean[N];

		dfs(arr, visited, N, 0);
		System.out.println(ans);
	}

	static void dfs(int[] arr, boolean[] visited, int N, int row) {
		if (row == N) {
			ans++;
			return;
		}
		for (int i = 0; i < N; i++) {
			if (!visited[i]) {
				visited[i] = true;
				arr[row] = i;
				if (check(arr, row))
					dfs(arr, visited, N, row + 1);
				visited[i] = false;
			}
		}
	}

	static boolean check(int[] arr, int row) {
		for (int i = 0; i < row; i++) {
			if (arr[row] == arr[i] || Math.abs(arr[row] - arr[i]) == row - i)
				return false;
		}
		return true;
	}
}