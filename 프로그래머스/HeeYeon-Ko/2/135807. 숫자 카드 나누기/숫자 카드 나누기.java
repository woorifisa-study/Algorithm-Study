import java.util.*;
class Solution {
    public int solution(int[] arrayA, int[] arrayB) {
        int answer = 0;
        
        // 각 배열의 최대공약수 구하기(유클리드 호제법)
        int a = arrayA[0];
        for(int i = 1; i < arrayA.length; i++){
            a = gcd(a, arrayA[i]);
        }
        
        int b = arrayB[0];
        for(int i = 1; i < arrayB.length; i++){
            b = gcd(b, arrayB[i]);
        }
        
        if(!isDivided(arrayB,a)){
            answer = Math.max(answer, a);
        }
        if(!isDivided(arrayA,b)){
            answer = Math.max(answer, b);
        }
        return answer;
    }
    
    // 유클리드 호제법
    public int gcd(int x, int y){
        if(y == 0){
            return x;
        }
        return gcd(y, x%y);
    }
    
    public boolean isDivided(int[] arr, int num){
        for(int n : arr){
            if(n%num == 0){
                return true;
            }
        }
        return false;
    }
}