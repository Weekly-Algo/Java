import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ_G4_2110_공유기_설치 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken()); //집의 수
        int C = Integer.parseInt(st.nextToken()); //공유기 수
        
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        Arrays.sort(arr); //오름차순 정렬

        int left = 1;
        int right = arr[N - 1] - arr[0]; //두 집의 최대 거리
        
        int answer = 0;

        while(left <= right) {
            int mid = (left + right) / 2;

            int count = 1; //첫 집에 공유기 설치
            int last = arr[0]; //마지막 공유기 위치

            for(int i = 1; i < N; i++) { //다음집부터 반복
                if(arr[i] - last >= mid) { //설정한 간격 이상이라면
                    //공유기 설치하기
                    count++;
                    last = arr[i];
                }
            }

            if(count < C) { //공유기 설치를 다 못했다면
                right = mid - 1; //최소거리 줄이기
            } else { //공유기 설치를 다 했다면
                answer = mid;
                left = mid + 1; //최소거리 늘리기
            }
        }

        System.out.println(answer);
    }
}
