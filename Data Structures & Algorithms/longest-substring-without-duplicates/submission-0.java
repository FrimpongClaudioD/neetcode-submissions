class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128];
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // Move 'left' past the previous occurrence (if inside the window)
            left = Math.max(left, lastSeen[c]);

            // Store right + 1 so default 0 means "not seen yet"
            lastSeen[c] = right + 1;
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}


            

            
