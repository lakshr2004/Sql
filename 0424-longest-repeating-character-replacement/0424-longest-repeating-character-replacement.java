class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> mpp = new HashMap<>();

        int low = 0;
        int high = 0;
        int maxFreq = 0;
        int len = 0;

        while (high < s.length()) {

            char ch = s.charAt(high);

            mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);

            maxFreq = Math.max(maxFreq, mpp.get(ch));

            high++;

            while ((high - low) - maxFreq > k) {

                char leftChar = s.charAt(low);

                mpp.put(leftChar, mpp.get(leftChar) - 1);

                low++;
            }

            len = Math.max(len, high - low);
        }

        return len;
    }
}