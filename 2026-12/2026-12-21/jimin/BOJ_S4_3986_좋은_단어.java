import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Stack;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); //단어의 개수
        int answer = 0;

        for(int i = 0; i < N; i++) {
            String str = br.readLine();
            Stack<Character> stack = new Stack<>(); //스택 생성

            for(int j = 0; j < str.length(); j++) {
                char c = str.charAt(j);

                if(!stack.isEmpty() && stack.peek() == c) { //비어있지 않고 같다면
                    stack.pop(); //제거
                } else {
                    stack.push(c); //비어 있거나 다르다면
                }
            }

            if(stack.isEmpty()) answer++; //개수증가
        }

        System.out.println(answer);
    }
}
