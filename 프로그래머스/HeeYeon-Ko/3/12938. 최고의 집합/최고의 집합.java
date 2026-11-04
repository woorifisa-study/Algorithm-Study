import java.util.*;
class Solution {
    public int[] solution(int n, int s) {
        int[] answer;
        
        if(n > s){
            return new int[] {-1};
        }
        
        answer = new int[n];
        
        for(int i = 0; i < n; i++){
            answer[i] = s / n; //몫
        }
        
        for(int i = 0; i < s%n; i++){
            answer[n-1-i]++; // 나머지
        }
        
        
        return answer;
    }
}