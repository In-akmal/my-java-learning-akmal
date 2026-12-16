class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {
        int n = arr.length;
        boolean[] seen = new boolean[n + 1];

        int repeating = -1;
        int missing = -1;

        // 1. Find repeating element
        for (int x : arr) {
            if (seen[x]) {
                repeating = x;
            } else {
                seen[x] = true;
            }
        }

        // 2. Find missing element
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                missing = i;
                break;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(repeating);
        ans.add(missing);
        return ans;
    }
}