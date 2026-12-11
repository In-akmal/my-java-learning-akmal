class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int insertpos=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                int temp = arr[insertpos];
                arr[insertpos]=arr[i];
                arr[i]=temp;
                
                insertpos++;
            }
        }
    }
}