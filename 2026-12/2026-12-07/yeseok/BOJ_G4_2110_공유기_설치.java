import java.io.*;
import java.util.*;

// https://www.acmicpc.net/problem/2110
public class BOJ_G4_2110_공유기_설치 {
    static int N, C;

    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        // 풀이
        // 첫 줄은 빈 칸이 여러 개일 수 있어서 StringTokenizer로 읽는다.
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        int[] houses = new int[N];
        for (int i = 0; i < N; i++) {
            houses[i] = Integer.parseInt(br.readLine().trim());
        }
        Arrays.sort(houses);

        // 어느 집에 놓을지를 고르지 않고, 답(가장 인접한 두 공유기 사이의 거리)을 먼저 정해 놓고 가능한지 묻는다.
        // 거리 d로 놓을 수 있으면 d보다 작은 거리로도 놓을 수 있다.
        // 그래서 거리를 키워 가면 "가능"이 이어지다가 어느 값부터 계속 "불가능"이고, 그 경계를 이분 탐색으로 찾는다.
        int lo = 1;                          // 집 좌표가 모두 다르므로 거리 1은 항상 가능하다.
        int hi = houses[N - 1] - houses[0];  // 양 끝 집 사이보다 멀리 놓을 수는 없다.
        int answer = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canInstall(houses, mid)) {
                answer = mid;   // 가능하다. 더 큰 거리가 되는지 본다.
                lo = mid + 1;
            } else {
                hi = mid - 1;   // 불가능하다. 이보다 큰 거리는 볼 필요가 없다.
            }
        }

        sb.append(answer).append('\n');
        System.out.print(sb);
    }

    // 인접한 공유기 사이의 거리가 모두 distance 이상이 되도록 C개를 놓을 수 있는가?
    // 첫 집에 놓고, 마지막으로 놓은 집에서 distance 이상 떨어진 집이 나올 때마다 놓는다.
    // 놓을 수 있을 때 미루면 다음 자리만 멀어지므로, 이렇게 놓는 것이 가장 많이 놓는 방법이다.
    private static boolean canInstall(int[] houses, int distance) {
        // 설치한 갯수
        int count = 1;
        // 마지막으로 설치한 집의 위치
        int last = houses[0];
        // i번째 집과 마지막으로 설치한 집의 위치 사이의 거리가
        // 현재 반복에서의 mid값보다 크다면

        for (int i = 1; i < N; i++) {
            if (houses[i] - last >= distance) {
                count++;
                last = houses[i];
            }
        }
        return count >= C;
    }

    public static void main(String[] args) throws IOException {
        solution();
    }
}
