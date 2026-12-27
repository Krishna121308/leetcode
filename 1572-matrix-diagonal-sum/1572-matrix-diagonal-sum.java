class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        for(int i=0;i<mat.length;i++){
            //pd(primary diagonal from top left to bottom right)
            sum+= mat[i][i];
            // sd(secondary diagonal from top right to bottom left)
            if(i != mat.length-1-i){
                sum+= mat[i][mat.length-1-i];
            }
        }
        return sum;
    }
}