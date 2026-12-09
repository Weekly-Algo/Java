import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Gold4_공유기설치 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); // n = 집의 개수
        int c = Integer.parseInt(st.nextToken()); // c = 공유기의 개수

        int[] houses = new int[n]; // 집 좌표 저장
        for(int i = 0; i < n; i++) {
            houses[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(houses); // 집 좌표를 오름차순으로 정렬!

        int left = 1; // 처음 왼쪽 기준 = 최소 거리 1
        int right = houses[n-1] - houses[0]; // 처음 오른쪽 기준 = 양 끝 집 사이 거리
        int answer = 0; // 가능한 거리 중 최댓값 저장

        while(left <= right) {
            int dist = (left + right) / 2; // 이번에 시험할 최소 거리

            int count = 1; // 첫 번째 집에는 무조건 설치
            int last = houses[0]; // 마지막으로 설치한 집 좌표
            for(int i = 1; i < n; i++) {
                if(houses[i] - last >= dist) { // dist 이상 떨어졌으면 설치
                    count++;
                    last = houses[i];
                }
            }

            if(count >= c) { // 가능 → 저장하고 더 크게
                answer = dist;
                left = dist + 1;
            } else { // 불가능 → 더 작게
                right = dist - 1;
            }
        }

        System.out.println(answer);
    }
}