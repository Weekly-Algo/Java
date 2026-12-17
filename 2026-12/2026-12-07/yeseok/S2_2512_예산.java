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

    public static void solution2() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 풀이
        // 이분탐색으로 풀 거다. low, hi, mid를 생각해 보자
        // lo = 1, hi = 요청액의 최댓값
        int N = Integer.parseInt(br.readLine());
        int[] arr = Arrays.stream(br.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int M = Integer.parseInt(br.readLine());
        int lo, mid, hi, answer;
        lo = 1;
        hi = 0;
        answer = 0;
        for (int i = 0; i < arr.length; i++) {
            hi = Math.max(hi, arr[i]);
        }
        // 이분탐색으로 상한값 구하기
        // lo == hi라면
        // 같은 값에 대해 판정을 하고
        // lo = mid + 1 또는 hi = mid - 1로 인해서
        // lo가 반드시 hi를 추월하므로 더 반복하지 않게 된다.
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            int budget = M;
            // mid로 각 자치단체에게 예산 할당
            for (int i = 0; i < arr.length; i++){
                // 상한액보다 큰 예산을 요구하면 상한액 할당
                if (arr[i] > mid) {
                    budget -= mid;
                    // 상한액과 같거나 작은 예산을 요구하면 그 값 할당
                } else {
                    budget -= arr[i];
                }
            }
            // 남은 예산이 0보다 같거나 크면 가능한 거고,
            // 지금 반복이 이전 반복보다 큰 상한액을 할당할 수 있는 상태
            if (budget >= 0) {
                answer = mid;
                lo = mid + 1;
                // 0보다 작으면 할당할 수 없는 케이스이므로
                // answer를 갱신하지 않고 상한액을 낮추기
            } else {
                hi = mid - 1;
            }
        }
        System.out.println(answer);
    }

    public static void main(String[] args) throws IOException {
        solution2();
    }
}
