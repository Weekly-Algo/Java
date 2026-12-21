import java.util.*;
import java.io.*;



public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int[] city = new int[n];
        
        String s = br.readLine();
        st = new StringTokenizer(s);
        
        int sum = 0; //지방의 요청액 총합
        for(int i = 0; i<n; i++){
            city[i] = Integer.parseInt(st.nextToken());
            sum += city[i];
        }
        Arrays.sort(city); //오름차순 정렬
        
        s = br.readLine();
        st = new StringTokenizer(s);
        
        int max = Integer.parseInt(st.nextToken()); //제한 예산
        int ans = 0;
        
        //지방 요청액 합산이 제한예산보다 적으면 
        if(sum <= max){ 
            ans = city[n-1];
        }else{
            for (int i = 0; i < n; i++) {
        // 현재 지방 요청액 * 남은 지방 수(n - i)보다 남은 예산이 적으면
        // 현재 지방부터 끝까지는 모두 남은 예산을 균등 분배
                if (max < city[i] * (n - i)) {
                    ans = max / (n - i);
                    break;
                }
        // 현재 지방 요청액을 줄 수 있다면 예산에서 차감하고 다음 지방으로.
                max -= city[i];
            }
        }
        
        System.out.println(ans);
       
            
        
        
    }
}