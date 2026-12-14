class Solution {
    public int[][] generateMatrix(int x) {
        int[][] arr = new int[x][x];

        int minr = 0, minc = 0,maxr = x-1,maxc =x-1;
        int val =1;
        
        while(minr<=maxr && minc<=maxc){
            //left to right
            for (int j = minc; j <= maxc; j++) {
                    arr[minr][j] = val++;
                }
                minr++;
            //top to bottom
            if (minr>maxr || minc>maxc) break;
            for(int i= minr ; i <=maxr ;i++){
                arr[i][maxc] = val++;
            }
            maxc--;
            //right to left
            if (minr>maxr || minc>maxc) break;
            for(int j=maxc ; j >= minc ;j--){
                arr[maxr][j]=val++;
            }
            maxr--;
            //bottom to top
            if (minr>maxr || minc>maxc) break;
            for(int i = maxr ; i>= minr ;i--){
                arr[i][minc]=val++;
            }
            minc++;
        }
        return arr;
    }
}