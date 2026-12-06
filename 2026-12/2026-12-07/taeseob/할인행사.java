import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        int[] box = new int[number.length];
        Map<String, Integer> map = new HashMap<>();
        int sum = 0;
        for(int i = 0 ; i < want.length; i++){
            sum += number[i];
            map.put(want[i],i);
        }
            
        for(int i = 0 ; i < sum;  i++)
            if(map.containsKey(discount[i]))box[map.get(discount[i])]++;        
    
        
        if(Arrays.equals(box,number)) answer++;;
        
        int flag = 0;
        for(int i = sum ; i < discount.length; i++){
            if(map.containsKey(discount[flag]))box[map.get(discount[flag++])]--;
            else flag++;
            if(map.containsKey(discount[i]))box[map.get(discount[i])]++;
            if(Arrays.equals(box,number)) answer++;
        }
        
        return answer;
    }
}