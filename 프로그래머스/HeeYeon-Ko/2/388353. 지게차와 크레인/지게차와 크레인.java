import java.util.*;
class Solution {
    
    static int n, m;
    static char[][] board;
    static int[] dr = {-1, 0, 1, 0}; //상우하좌
    static int[] dc = {0, 1, 0, -1}; 
    
    public int solution(String[] storage, String[] requests) {
        int answer = 0;
        
        int w = storage[0].length();
        int h = storage.length;
        n = h + 2; // 테두리 덧대기
        m = w + 2;
        board = new char[n][m];
        
        // board 채우기(테두리는 빈칸)
        for(int i = 0; i < h; i++){
            for(int j = 0; j < w; j++){
                board[i+1][j+1] = storage[i].charAt(j);
            }
        }

        for(String req : requests){
            char ch = req.charAt(0);
            if(req.length() == 1){
                forklift(ch); // 지게차
            }
            else crane(ch); // 크레인
        }
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] != 0){
                    answer++;
                }
            }
        }
        return answer;
    }
    
    // 지게차(바깥과 이어진 빈칸에 붙어있는 ch만 제거)
    public void forklift(char ch){
        
        // 지게차를 쓸 때마다 visited 새로 만들기
        boolean[][] visited = new boolean[n][m]; 
        Deque<Con> stack = new ArrayDeque<>(); 
        List<Con> targets = new ArrayList<>();
        
        stack.push(new Con(0, 0));
        visited[0][0] = true;
        
        while(!stack.isEmpty()){
            Con con = stack.pop();
            
            for(int i = 0; i < 4; i++){
                int nr = con.x + dr[i];
                int nc = con.y + dc[i];
                
                if(nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                if(visited[nr][nc]) continue;
                
                visited[nr][nc] = true;
                if(board[nr][nc] == 0){ // 지게차가 지나갈 수 있으니까
                    stack.push(new Con(nr, nc));
                } else if(board[nr][nc] == ch){
                    targets.add(new Con(nr, nc));
                }
            }
        }
        
        for(Con con : targets){
            board[con.x][con.y] = '\0';
        }
        
    }
    
    // 크레인
    public void crane(char ch){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(board[i][j] == ch){
                    board[i][j] = '\0';
                }
            }
        }
    }
    
    class Con{
        int x, y;
        
        Con(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
}