import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 수열 길이
        int[] num = new int[n];
        List<Integer> list = new ArrayList<>();

        String line = br.readLine();
        st = new StringTokenizer(line);

        for (int i = 0; i < n; i++) {
            num[i] = Integer.parseInt(st.nextToken());
            int target = num[i];

            if (list.isEmpty() || list.get(list.size() - 1) < target) {
                list.add(target);
            } else {
                int idx = lowerBound(list, target);
                list.set(idx, target);
            }
        }

        System.out.println(list.size());
    }

    // list에서 target 이상의 값이 처음 등장하는 인덱스(0 ~ list.size() - 1)를 반환
    private static int lowerBound(List<Integer> list, int target) {
        int lo = 0;
        int hi = list.size() - 1;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (list.get(mid) >= target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}