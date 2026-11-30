import java.util.*;
import java.io.*;

public class G4_1806_부분합 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0;
        int sum = 0;
        int answer = n + 1; // 길이

        for(int right = 0; right < n; right++) {
            sum += arr[right];

            // 투포인터 사용
            while(sum >= s) {
                answer = Math.min(answer, right - left + 1);

                sum -= arr[left];
                left++;
            }
        }

        if(answer == n + 1)
            answer = 0;
        System.out.println(answer);
    }
}
