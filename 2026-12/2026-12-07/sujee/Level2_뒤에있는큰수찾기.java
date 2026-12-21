import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        int n = numbers.length;
        int[] answer = new int[n];
        Arrays.fill(answer, -1); // 기본값 = 뒤에 큰 수 없음

        Stack<Integer> stack = new Stack<>(); // 아직 답을 못 찾은 인덱스 저장

        for(int i = 0; i < n; i++) {
            // 스택 맨 위 숫자보다 지금 숫자가 크면 → 그 칸의 답은 지금 숫자!
            while(!stack.isEmpty() && numbers[stack.peek()] < numbers[i]) {
                answer[stack.pop()] = numbers[i];
            }
            stack.push(i); // 지금 칸은 아직 답을 모르니까 스택에 넣기
        }

        return answer; // 스택에 남은 칸은 -1 그대로
    }
}



/*
import java.util.*;

class Solution {
    public int[] solution(int[] numbers) {
        int n = numbers.length;
        int[] answer = new int[n];
        Arrays.fill(answer, -1);
        a : for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                if(numbers[i] < numbers[j]){
                    answer[i] = numbers[j];
                    continue a;
                }

            }

        }

        return answer;
    }
}
*/