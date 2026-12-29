import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Queue<Integer> queue = new ArrayDeque<>();
        int[] result = new int[progresses.length];
        int index = 0;
        
        for (int i = 0; i < progresses.length; i++) {
            // int day = (100 - progresses[i]) / speeds[i];
            int day = (int) Math.ceil((100.0 - progresses[i]) / speeds[i]);
            queue.offer(day);
        }
        
        while (!queue.isEmpty()) {
            int day = queue.poll();
            int count = 1;
            
            while (!queue.isEmpty() && queue.peek() <= day) {
                queue.poll();
                count++;
            }
            result[index] = count;
            index++;
        }
        
        return Arrays.copyOf(result, index);
    }
}

/*
progress: 각 기능의 현재 개발 진행률
speeds: 하루에 개발할 수 있는 진행률

(100 - progresses) / speeds = 개발 완료 일수

만약에 A, B, C 중에서 B가 먼저 완료가 되더라도 A가 개발 중이면 배포 불가

1. 개발 완료 일수 저장할 큐 생성
2. 큐에 저장 -> 같은 날 배포할 기능 묶기
3. 각 배포에 포함된 기능 개수를 배열에 저장 후 반환
*/