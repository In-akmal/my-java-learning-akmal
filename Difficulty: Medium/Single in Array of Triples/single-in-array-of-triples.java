class Solution {
    public int getSingle(int[] arr) {
        // code here
        int result = 0;
        
        for (int bit = 0; bit < 32; bit++) {
            
            int bitSum = 0;
            
            for (int num : arr) {
                if (((num >> bit) & 1) == 1) {
                    bitSum++;
                }
                
            }
            
            if (bitSum % 3 != 0) {
                result |= (1 << bit);
            }
        }
        return result;
    }
}