import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ_G4_부분합 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        //투포인터 초기화
        int start = 0;
        int end = 0;

        int sum = 0;
        int answer = Integer.MAX_VALUE; //가장 짧은 구간 길이

        while(true) { 
            if(sum >= S) { //목표 이상이면
                answer = Math.min(answer, end - start);
                sum -= arr[start]; //구간의 맨 앞 숫자를 빼고
                start++; //시작 위치 이동
            } else if(end < N) { //목표 이하지만 숫자가 남았다면
                sum += arr[end]; //다음 숫자를 추가
                end++; //끝 위치 이동
            } else {
                break;
            }
        }

        if(answer == Integer.MAX_VALUE) { //만족하지 못한다면
            System.out.println(0);
        } else {
            System.out.println(answer);
        }
    }
    
}