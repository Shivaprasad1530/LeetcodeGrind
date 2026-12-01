import java.util.*;
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix[0].length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i=0;i<n;i++){
            int a = 0,b=n-1;
            while(a<b){
                int t = matrix[i][a];
                matrix[i][a] = matrix[i][b];
                matrix[i][b] = t;
                a++;
                b--;
            }
        }
    }
}