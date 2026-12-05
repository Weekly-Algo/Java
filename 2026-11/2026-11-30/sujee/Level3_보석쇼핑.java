import java.util.*;
class Solution {
    public int[] solution(String[] gems) {
        int[] answer = {};

        HashSet<String> set = new HashSet<>();
        for(String s : gems) {
            set.add(s);
        } // 종류 수 = set 의 사이즈

        HashMap<String,Integer> map = new HashMap<>();

        int start = 0;
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;   // 최단 구간의 시작
        int minEnd = 0;     // 최단 구간의 끝
        for(int end = 0; end < gems.length; end++){
            if(map.containsKey(gems[end])) map.put(gems[end], map.get(gems[end])+1);
            else map.put(gems[end], 1);

            while (map.size() == set.size()) {
                if(end - start + 1 < minLength) {
                    minLength = end - start + 1;
                    minStart = start;
                    minEnd = end;
                }

                if(map.get(gems[start]) > 1) map.replace(gems[start], map.get(gems[start])-1);
                else map.remove(gems[start]);
                start++;
            }
        }
        answer = new int[]{minStart + 1, minEnd + 1};
        return answer;
    }
}