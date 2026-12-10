import java.util.*;
class Solution {
    public int solution(int[][] sizes) {
        
        for(int[] size : sizes){
            Arrays.sort(size);
        }
        
        int max_row = sizes[0][0];
        int max_col = sizes[0][1];
        
        for(int[] size: sizes){
            if(max_row < size[0]){
                max_row = size[0];
            }
            
            if(max_col < size[1]){
                max_col = size[1];
            }
        }
        
        return max_row * max_col;
    }
}