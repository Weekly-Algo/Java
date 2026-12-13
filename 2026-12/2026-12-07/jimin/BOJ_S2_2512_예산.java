import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_S2_2512_예산 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        int sum = 0; //합계
        int left = 0; //최소값
        int right = 0; //최대값
        
        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            sum += arr[i];

            if(arr[i] > right) right = arr[i]; //최대값 찾기
        }
        
        int M = Integer.parseInt(br.readLine()); //총예산
        
        int answer = 0;
        
        while(left <= right) {
            int mid = (left + right) / 2;
            int total = 0;

            //각 지급 예산 구하기
            for(int i = 0; i < N; i++) {
                if(arr[i] <= mid) {
                    total += arr[i];
                } else {
                    total += mid;
                }
            }

            //총예산과 비교하기
            if(total > M) { //초과한다면
                right = mid - 1;
            } else { //이하라면
                answer = mid;
                left = mid + 1;
            }
        }

        System.out.println(answer);
    }
}
