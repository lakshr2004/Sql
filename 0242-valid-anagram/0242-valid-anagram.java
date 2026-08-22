class Solution {
    public boolean isAnagram(String s, String t) {
        
        HashMap<Character,Integer> mpp1 = new HashMap<>();
        HashMap<Character,Integer> mpp2 = new HashMap<>();

        for(int i = 0 ; i < s.length() ; i++ ){
            char ch1 = s.charAt(i);
            mpp1.put(ch1 , mpp1.getOrDefault(ch1 , 0) + 1);
        }
        for(int i = 0 ; i < t.length() ; i++ ){
            char ch2 = t.charAt(i);
            mpp2.put(ch2 , mpp2.getOrDefault(ch2 , 0) + 1);
        }

        if (mpp1.size() != mpp2.size()) {
    return false;
}

for (char ch : mpp1.keySet()) {
    if (!mpp1.get(ch).equals(mpp2.getOrDefault(ch, 0))) {
        return false;
    }
}

return true;


    }
}