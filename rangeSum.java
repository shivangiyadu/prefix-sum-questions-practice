


// Code -----------------------------------

public class Solution {
    public long[] rangeSum(int[] A, int[][] B) {
        
        long result[]=new long[B.length];
        long prefix[]=new long[A.length];

        for(int i=0;i<A.length;i++)
        {
            if(i==0)
            {
                prefix[i]=A[i];
            }
            else{
                prefix[i]=prefix[i-1]+A[i];
            }
        }

        for(int i=0;i<B.length;i++)
        {
            int L=B[i][0];
            int R=B[i][1];

            if(L==0)
            {
                result[i]=prefix[R];
            }
            else{
                result[i]=prefix[R]-prefix[L-1];
            }
        }
        return result;
    }
}

