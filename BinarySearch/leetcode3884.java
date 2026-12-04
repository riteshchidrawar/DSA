// 3884. First Matching Character From Both Ends
package BinarySearch;

class leetcode3884 {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char[] strarr = s.toCharArray();
        for (int i = 0; i < n; i++) {
            if (strarr[i] == strarr[n - i - 1]) {
                return i;
            }
        }
        return -1;
    }
}