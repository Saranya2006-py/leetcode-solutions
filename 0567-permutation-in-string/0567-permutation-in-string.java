class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Fill frequencies for s1 and the first window of s2
        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        // Slide the window over the rest of s2
        for (int i = 0; i < s2.length() - s1.length(); i++) {
            if (matches(s1Count, windowCount)) {
                return true;
            }
            // Add next character entering the window
            windowCount[s2.charAt(i + s1.length()) - 'a']++;
            // Remove character leaving the window
            windowCount[s2.charAt(i) - 'a']--;
        }

        // Check the final window
        return matches(s1Count, windowCount);
    }

    private boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}