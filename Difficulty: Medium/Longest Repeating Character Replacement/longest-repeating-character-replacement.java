class Solution {
     public int longestSubstr(String s, int k) {
         int[] count = new int[26];
         int left = 0;
         int maxFreq = 0;
         int maxLen = 0;

         for (int right = 0; right < s.length(); right++) {
             int idx = s.charAt(right) - 'A';
             count[idx]++;
             maxFreq = Math.max(maxFreq, count[idx]);

             // Shrink window if replacements needed exceed k
             while ((right - left + 1) - maxFreq > k) {
                 count[s.charAt(left) - 'A']--;
                 left++;
             }

             maxLen = Math.max(maxLen, right - left + 1);
         }

         return maxLen;
     }
 }
