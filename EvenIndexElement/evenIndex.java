public class Solution {

    // Shivangi

    public int[] sumOfEvenIndexedElements(int[] A, int[][] B) {

        int prefixsum[]=new int[A.length];
        prefixsum[0]=A[0];
       
        for(int i=1;i<A.length;i++)
        {
            if(i%2==0)
            {
                prefixsum[i]=prefixsum[i-1]+A[i];      
            }
            else 
            {
                prefixsum[i]=prefixsum[i-1];
            }
        }
        int result[]=new int[B.length];

        for(int i=0;i<B.length;i++)
        {
            int start=B[i][0];
            int end=B[i][1];

            if(start==0)
            {
                result[i]=prefixsum[end];
            }
            else{
                result[i]=prefixsum[end]-prefixsum[start-1];
            }
        }
       return result;