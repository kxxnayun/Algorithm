import java.util.*;

class Solution {
    boolean solution(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        
        if (s.charAt(0) == ')')
            return false;
        
        if (s.charAt(s.length() - 1) == '(')
            return false;
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(')
                stack.push(s.charAt(i));
            else
                if (stack.isEmpty())
                    return false;
                else
                    stack.pop();
        }
        
        // return true;
        return stack.isEmpty();
        
    }
}

/*
1. 처음과 끝 검사
2. ( -> 스택에 추가
3. ) -> 비어 있으면 false 반환 / 비어 있지 않으면 pop으로 제거

*/

// class Solution {
//     boolean solution(String s) {
//         char first = s.charAt(0);
//         char last = s.charAt(s.length() - 1);

//         return first == '(' && last == ')';
//     }
// }

/* 
1. 처음과 끝이 ()로 괄호가 닫혀야 함
2. 중간 괄호는 다 필요 없음
3. 처음과 마지막만 검사 후 반환
*/