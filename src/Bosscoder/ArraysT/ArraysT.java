package Bosscoder.ArraysT;

public class ArraysT {
    // LC: 786

    public int maxChunksToSorted(int[] arr) {
        // Logic Max[i]  <= Min[i]
        int[] max = new int[arr.length];
        int[] min = new int[arr.length];

        max[0] = Integer.MIN_VALUE;
        min[arr.length-1] = arr[arr.length-1];

        for(int i=1; i<arr.length;i++){
            max[i] = Math.max(max[i-1],arr[i-1]);
        }
        for(int i=arr.length-2; i>=0;i--){
            min[i] = Math.min(min[i+1],arr[i]);
        }
        int result=0;

        for (int i=0; i<arr.length;i++){
            if(max[i] <= min[i]){
                result++;
            }
        }

        return result;
    }

    public int findAllSubMatrix(int[][] arr){
        int res=0;
        int n= arr.length;
        for(int i=0; i<arr.length;i++){
            for (int j = 0; j < arr.length; j++) {
                res +=((( i+1 ) * (j+1)) * ( (n-i)  * (n-j) ) * arr[i][j]);
            }
        }
        System.out.println(res);
        return res;
    }

    public static void main(String[] args) {
    ArraysT arraysT = new ArraysT();
    arraysT.findAllSubMatrix(new int[][]{{1,1},{1,1}});
    }
}
