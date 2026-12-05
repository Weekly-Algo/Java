import java.io.*;
import java.util.*;

public class S4_9012_괄호 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for(int t = 0; t < T; t++) {
            Stack<Character> stack = new Stack<>();
            char[] arr = br.readLine().toCharArray();

            String answer = "YES";

            for(char c : arr) {
                if(c == '(')
                    stack.push(c);
                else {
                    // 여는 괄호가 없음
                    if(stack.isEmpty()) {
                        answer = "NO";
                        break;
                    }

                    stack.pop();
                }
            }

            // 괄호가 남아있음
            if(!stack.isEmpty())
                answer = "NO";

            System.out.println(answer);
        }
    }
}
