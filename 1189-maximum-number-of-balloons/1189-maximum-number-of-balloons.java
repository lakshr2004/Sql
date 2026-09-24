class Solution {
    public int maxNumberOfBalloons(String text) {
        
        String s = "balloon";

        HashMap<Character,Integer>mpp1 = new HashMap<>();
        HashMap<Character,Integer>mpp2 = new HashMap<>();

        for(int i = 0 ; i < text.length() ; i++){
            char ch = text.charAt(i);
            mpp1.put(ch,mpp1.getOrDefault(ch , 0) + 1);
        }

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            mpp2.put(ch,mpp2.getOrDefault(ch , 0) + 1);
        }

        int count = Integer.MAX_VALUE;

        for(char ch : mpp2.keySet()) {
            if(!mpp1.containsKey(ch)) {
                return 0;
            }
            int current = mpp1.get(ch) / mpp2.get(ch);
            count = Math.min(count, current);
        }
        return count;
        }
}