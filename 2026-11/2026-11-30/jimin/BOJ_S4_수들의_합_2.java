import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_S4_수들의_합_2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int start = 0;
        int end = 0;

        int sum = 0;
        int answer = 0;

        while(true) {
            if(sum >= M) { //목표숫자 이상이라면
                if(sum == M) answer++; //목표숫자라면
                sum -= arr[start]; //맨 앞 숫자 제거
                start++; //start 이동
            } else if(end < N) { //목표숫자보다 작지만 다음 숫자가 있다면
                sum += arr[end]; //다음 숫자를 추가
                end++; //end 이동
            } else {
                break;
            }
        }

        System.out.println(answer);
    }
}
