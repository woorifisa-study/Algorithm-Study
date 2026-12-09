import java.util.*;
class Solution {
    public int solution(String[][] clothes) {
        int answer = 1;
        
        HashMap<String, Integer> hashmap = new HashMap<>();
        
        for(String[] str : clothes){
            hashmap.put(str[1], hashmap.getOrDefault(str[1], 0) + 1);
        }
        
        for(String key : hashmap.keySet()){
            answer *= hashmap.get(key) + 1;
        }
        
        return answer-1;
    }
}