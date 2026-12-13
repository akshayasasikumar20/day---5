
class Solution {
    public int firstUniqChar(String s) {

        // Step 1: Create frequency array
        int[] freq = new int[26];

        // Step 2: Count each character
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 3: Find first non-repeating character
        for (int i = 0; i < s.length(); i++) {

            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        // Step 4: No unique character found
        return -1;
    }
}
