import java.util.*;

class Solution {
    public int solution(int[][] targets) {
        // end 기준 오름차순 정렬
        Arrays.sort(targets, (a, b) -> Integer.compare(a[1], b[1]));
        
        int ans = 1;  // 요격 미사일 개수, 첫 미사일은 요격에 포함
        int currEnd = targets[0][1];  // 첫 미사일의 end 지점
        
        for (int i = 1; i < targets.length; i++) {
            int nextStart = targets[i][0];
            int nextEnd = targets[i][1];
            
            // 기존 요격 위치로 함께 요격 가능한 경우
            if (nextStart < currEnd)
                continue;
            
            // 기존 요격으로 처리할 수 없으므로 새로운 요격 미사일 발사
            else {
                currEnd = nextEnd;
                ans++;
            }
        }
        
        return ans;
    }
}