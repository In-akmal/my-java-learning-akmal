class Solution {
    int majorityElement(int arr[]) {
        // code here
        int candidate=0;
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(count == 0){
                candidate= arr[i];
            }
            count += (arr[i] == candidate) ? 1:-1;
        }
        // Pass 2: Verify candidate appears strictly more than n / 2 times
                int freq = 0;
                for (int num : arr) {
                    if (num == candidate) {
                        freq++;
                    }
                }

                return (freq > arr.length / 2) ? candidate : -1;
        
    }
}