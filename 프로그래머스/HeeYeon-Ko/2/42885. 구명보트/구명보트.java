import java.util.*;
class Solution {
    public int solution(int[] people, int limit) {
        int answer = 0;
        
        Arrays.sort(people);
        int minidx = 0; // 가장 가벼운 사람
        int maxidx = people.length - 1; // 가장 무거운 사람
        
        while(minidx <= maxidx){
            if(people[minidx] + people[maxidx] <= limit){
                minidx++;
            }
            maxidx--;
            answer++;
        }
        
        return answer;
    }
}