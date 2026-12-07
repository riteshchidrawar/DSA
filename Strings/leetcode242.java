// 242. Valid Anagram
package Strings;

import java.util.*;

// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length() != t.length()) return false;
//         char [] arrs = s.toCharArray();
//         char [] arrt = t.toCharArray();
//         Arrays.sort(arrs);
//         Arrays.sort(arrt);

//         return Arrays.equals(arrs, arrt);
//     }
// }

// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length()!=t.length()) return false;

//         int[] freq = new int[26];
//         for(int i=0; i<s.length(); i++){
//             freq[s.charAt(i) - 'a']++;
//             freq[t.charAt(i) - 'a']--;
//         }

//         for(int count : freq){
//             if(count!=0){
//                 return false;
//             }
//         }
//         return true;
//     }
// }

class leetcode242 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            map1.put(ch1, map1.getOrDefault(ch1, 0) + 1);
            map2.put(ch2, map2.getOrDefault(ch2, 0) + 1);
        }
        return map1.equals(map2);
    }
}
