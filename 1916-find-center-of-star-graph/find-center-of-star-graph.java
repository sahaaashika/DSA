class Solution {
    public int findCenter(int[][] edges) {
        int[] freq= new int[edges.length+1];
        int x=edges[0][0],y=edges[0][1];
        for(int i=1;i<edges.length; i++){
            for(int j=0;j<2;j++){
                if(edges[i][j]==x)
                return x;
                if(edges[i][j]==y)
                return y;
            }
        }
        return x;
    }
}