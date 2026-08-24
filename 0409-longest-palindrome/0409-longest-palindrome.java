class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> mpp = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);
        }

        int res = 0;
        boolean odd = false;

        for (char ch : mpp.keySet()) {
            int freq = mpp.get(ch);

            if (freq % 2 == 0) {
                res = res + freq;
            } else {
                res = res + freq - 1;
                odd = true;
            }
        }

        if (odd) {
            res++;
        }

        return res;
    }
}