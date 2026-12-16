class Solution {
  int missingNum(int arr[]) {
    // code here
    long n = arr.length + 1L;
    long expectedSum = n * (n + 1L) / 2L;
    long actualSum = 0L;

    for (int x : arr) {
      actualSum += x;
    }

    return (int)(expectedSum - actualSum);
  }
}