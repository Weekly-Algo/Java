class Solution {
    // 맨 앞이나 맨 끝에서 카드 한장 가져올 수 있음
    // k는 뽑을 카드 갯수, 최대 점수가 되려면 남는 카드 합이 최소여야 함
    // 양끝에서만 뽑으니까 남는 카드는 항상 붙어 있음
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;
        int m = n - k; // 남는 카드 갯수

        int sum = 0;
        for (int x : cardPoints) {
            sum += x;
        }

        // 남는 카드 없으면 전부 뽑는 거라 전체 합
        if (m == 0) return sum;

        int left = 0; // 남는 카드 중 맨 왼쪽
        int cnt = 0;  // 지금 담은 카드 갯수
        int curr = 0; // 지금 담은 카드 합
        int min = Integer.MAX_VALUE;

        for (int right = 0; right < n; right++) {
            // 오른쪽 카드 담기
            curr += cardPoints[right];
            cnt++;

            // m장 다 차면 최소인지 비교하고 왼쪽 카드 빼기
            if (cnt == m) {
                min = Math.min(min, curr);
                curr -= cardPoints[left];
                left++;
                cnt--;
            }
        }

        // 전체 합 - 남는 카드 최소 합 = 최대 점수
        return sum - min;
    }
}