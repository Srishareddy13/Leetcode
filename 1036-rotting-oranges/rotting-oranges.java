class Solution {
    public int orangesRotting(int[][] grid) {
        
        int r=grid.length;
        int c=grid[0].length;

        Queue<int[]> queue=new LinkedList<>();
        int fresh=0;
        int minutes=0;

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]==1){
                    fresh++;
                }
                else if(grid[i][j]==2){
                   queue.add(new int[]{i,j});
                }
            }
        }
            int[] dr={-1,1,0,0};
            int[] dc={0,0,-1,1};
            while(!queue.isEmpty()&& fresh>0){

                int size=queue.size();

                for(int i=0;i<size;i++){
                    int[] current=queue.poll();

                    int rk=current[0];
                    int ck=current[1];

                    for(int d=0;d<4;d++){

                        int nr=rk+dr[d];
                        int nc=ck+dc[d];

                        if(nr>=0 && nr<r && nc>=0 && nc<c && grid[nr][nc]==1){
                            grid[nr][nc]=2;
                            fresh--;
                            queue.add(new int[]{nr,nc});
                        }
                    }
                }
                minutes++;
            }
            if(fresh>0){
                return -1;
            }
            
        return minutes;
    }
}