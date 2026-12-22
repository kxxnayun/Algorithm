import java.util.*;

class Solution {
    public int solution(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        // return nums.length / 2;
        // 서로 다른 포켓몬 종류의 개수와 선택할 수 있는 최대 마릿수 중 작은 수 반환
        return Math.min(nums.length / 2, set.size());
    }
}