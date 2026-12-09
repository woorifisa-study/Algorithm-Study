import java.util.*;
class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        HashMap<String, Integer> hashmap = new HashMap<>();
        
        for(String name : participant){
            hashmap.put(name, hashmap.getOrDefault(name, 0) + 1);
        }
        
        for(String com : completion){
            hashmap.put(com, hashmap.get(com) - 1);
        }
        
        for(String str : hashmap.keySet()){
            if(hashmap.get(str) != 0){
                answer = str;
            }
        }
        
        return answer;
    }
}