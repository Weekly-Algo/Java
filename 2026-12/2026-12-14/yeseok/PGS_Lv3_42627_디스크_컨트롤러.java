import java.util.*;

// https://school.programmers.co.kr/learn/courses/30/lessons/42627
class Solution {
    // 구해야 하는 것은 '평균 반환 시간'이다. 요청 ~ 반환까지 걸린 시간의 평균.
    public int solution(int[][] jobs) {
        int answer = 0;
        int curMs = 0;
        Queue<Task> q = new PriorityQueue<>();
        List<Task> arr = new ArrayList<>();
        for (int i = 0; i < jobs.length; i++) {
            arr.add(new Task(i, jobs[i][0], jobs[i][1]));
        }
        Collections.sort(arr, (t1, t2) -> t1.requestMs - t2.requestMs);
        // 요청 시각이 현재 시각 이하인 작업을 전부 큐에 넣는다.
        // 정렬되어 있으니까 넘어가는 시간을 만나면 그 이상은 전부 넣을 필요 없는 작업들
        int next = 0;
        while (next < arr.size() || !q.isEmpty()){
            for (int i = next; i < arr.size(); i++){
                if (arr.get(i).requestMs > curMs) {
                    break;
                }
                q.offer(arr.get(i));
                next++;
            }
            // 큐가 비어있지 않으면 하나 꺼내고, 현재 시각을 그 작업의 종료 시각으로 옮긴다.
            if (!q.isEmpty()){
                Task task = q.poll();
                // 들어가는 순간 종료시간이 정해지므로, returnMs 확정한다
                // 현재시간 + 소요시간 - 요청시간
                task.returnMs = curMs + task.costMs - task.requestMs;
                // 어차피 하나가 들어간 순간 작업이 나올 때까지 다른 작업 못하니까
                // 소요시간만큼 현재시간을 진행시킨다.
                // 다음 반복에서 진행된 시간 이하에 요청이 들어온 작업들이 큐에 들어갈 것이다
                curMs += task.costMs;
                // 큐가 비어있다면 다음 요청이 들어오는 시각으로 시간을 이동시킨다
                // 그러면 다음 반복에서 큐에 다음 작업이 들어간다.
            } else {
                curMs = arr.get(next).requestMs;
            }
        }
        for (int i = 0; i < arr.size(); i++) {
            answer += arr.get(i).returnMs;
        }
        answer /= arr.size();
        return answer;
    }

    class Task implements Comparable<Task> {
        int idx;
        int requestMs;
        int returnMs;
        int costMs;

        public Task(int idx, int requestMs, int costMs){
            this.idx = idx;
            this.requestMs = requestMs;
            this.returnMs = -1;
            this.costMs = costMs;
        }

        @Override
        public int compareTo(Task other){
            if (this.costMs != other.costMs) return this.costMs - other.costMs;
            else if (this.requestMs != other.requestMs) return this.requestMs - other.requestMs;
            else return this.idx - other.idx;
        }

        @Override
        public String toString(){
            return "idx: " + idx + " requestMs: " + requestMs + " returnMs: " + returnMs + " costMs: " + costMs;
        }
    }
}
