import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class BOJ_S4_수_찾기 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(arr); //오름차순 정렬
        
        int M = Integer.parseInt(br.readLine());
        int[] questArr = new int[M];
        
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < M; i++) {
            questArr[i] = Integer.parseInt(st.nextToken());
        }
        
        for(int i = 0; i < M; i++) {
            int left = 0;
            int right = N - 1;
            int answer = 0;
            
            while(left <= right) {
                int mid = (left + right) / 2;

                if(questArr[i] == arr[mid]) {
                    answer = 1;
                    break;
                } else if(questArr[i] < arr[mid]) {
                    right = mid - 1; //왼쪽 탐색
                } else {
                    left = mid + 1; //오른쪽 탐색
                }
            }

            System.out.println(answer);
        }
    }
}
