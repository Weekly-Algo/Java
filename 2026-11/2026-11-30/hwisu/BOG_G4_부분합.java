import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        
        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        int left = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        
        // 오른쪽을 하나씩+
        for (int right=0; right<n; right++) {
            sum += arr[right];
            
            // 합이 S 이상이면 왼쪽을-
            while (sum >= s) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= arr[left];
                left++;
            } // while
        } // for
        
        if (minLen == Integer.MAX_VALUE) {
            System.out.println(0);
        }
        else {
            System.out.println(minLen);
        }
        
    } // main
}