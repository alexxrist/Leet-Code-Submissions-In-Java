// Given a string s, find the length of the longest without duplicate characters.
import java.util.HashSet;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> newSet = new HashSet<Character>(); // We use a hashset, to include only the characters we have seen once

        int length = s.length(); 
        int start = 0, maxLength = 0;
        for(int i = 0; i < length; i++) { 
            if(!newSet.contains(s.charAt(i))) // If the set doesn't contain that char already, we just insert it
                newSet.add(s.charAt(i)); 
            else { // But, if it does: 
                int count = newSet.size();  // We count how many exclusive characters we had found until then
                maxLength = (count > maxLength) ? count : maxLength; // And we compare with the maximum length we had found until then
                while(s.charAt(i) != s.charAt(start)) { // Then, we remove characters from the set, until we find the one
                    newSet.remove(s.charAt(start)); // that doesn't make the substring correct
                    start++;
                }
                start++; // We increment once, since it was stopped at the same character as the one the index i is on.
            }
        }
        if(maxLength == 0) // If every character was not repeated, then the whole string is the answer
            maxLength = length;
        else if(newSet.size() > maxLength) // In case the correct answer was in the end, we just check and act accordingly
            maxLength = newSet.size();

        return maxLength;
    }
}