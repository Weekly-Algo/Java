import java.io.*;
import java.util.*;

// https://acmicpc.net/problem/2512
public class S2_2512_예산 {
    public static void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 풀이
        int n = Integer.parseInt(br.readLine());
        int[] numbers = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int totalBudget = Integer.parseInt(br.readLine());
        int answer = 0;
        List<BudgetRequest> budgetRequests = new ArrayList<>();
        for (int i = 0; i < n; i++){
            budgetRequests.add(new BudgetRequest(numbers[i], 0, false));
        }
        Collections.sort(budgetRequests, Collections.reverseOrder());
        while (totalBudget >= n && n > 0){
            int assignedCnt = 0;
            for (int i = 0; i < n; i++){
                BudgetRequest curr = budgetRequests.get(i);
                if (!curr.isAssigned){
                    curr.assignedAmount++;
                    totalBudget--;
                }
                if (curr.checkIsAssigned()){
                    curr.isAssigned = true;
                    assignedCnt++;
                }
            }
            n -= assignedCnt;
        }
        answer = budgetRequests.get(0).assignedAmount;
        System.out.print(answer);
    }

    static class BudgetRequest implements Comparable<BudgetRequest> {
        int requestAmount;
        int assignedAmount;
        boolean isAssigned;

        public BudgetRequest(int requestAmount, int assignedAmount, boolean isAssigned){
            this.requestAmount = requestAmount;
            this.assignedAmount = assignedAmount;
            this.isAssigned = isAssigned;
        }

        public boolean checkIsAssigned(){
            return requestAmount == assignedAmount;
        }

        @Override
        public int compareTo(BudgetRequest o) {
            return requestAmount - o.requestAmount;
        }
    }

    public static void main(String[] args) throws IOException {
        solution();
    }
}
