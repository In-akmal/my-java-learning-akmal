class Solution {
    public ArrayList<String> palindromicSubstr(String s) {
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i, seen);     // odd-length palindromes
            expand(s, i, i + 1, seen); // even-length palindromes
        }

        return new ArrayList<>(seen);
    }

    private void expand(String s, int left, int right, Set<String> seen) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            seen.add(s.substring(left, right + 1));
            left--;
            right++;
        }
    }
}