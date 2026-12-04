// 3. Longest Substring Without Repeating Characters

package Strings;

import java.util.HashSet;

// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//         int maxlength = 0;
//         for(int i=0; i<s.length(); i++){
//             HashSet<Character> set = new HashSet<>();
//             for(int j=i; j<s.length(); j++){
//                 char ch = s.charAt(j);
//                 if(set.contains(ch)){
//                     break;
//                 }
//                 set.add(ch);
//                 maxlength = Math.max(maxlength, j-i+1);
//             }
//         }
//         return maxlength;
//     }
// }

class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxlength = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            maxlength = Math.max(maxlength, right - left + 1);
        }
        return maxlength;
    }
}