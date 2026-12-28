import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        
        for (int i = 0; i < arr.length; i++) {
            if (i > 0 && arr[i] == arr[i-1])
                continue;
            stack.push(arr[i]);
        }
        
        int[] answer = new int[stack.size()];
        
        for (int i = answer.length - 1; i >= 0; i--) {
            answer[i] = stack.pop();
        }
        
        return answer;
        
    }
}

/* 
1. 배열에 숫자 입력
2. 그 배열을 스택으로 하나씩 넣기 -> 중복 검사도 해야됨
3. 스택 출력
*/