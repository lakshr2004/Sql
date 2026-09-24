class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer>mpp1 = new HashMap<>();
        HashMap<Character,Integer>mpp2 = new HashMap<>();

        for(int i = 0 ; i < ransomNote.length() ; i++){
            char ch = ransomNote.charAt(i);
            mpp1.put(ch,mpp1.getOrDefault(ch,0) + 1);
        }
        for(int i = 0 ; i < magazine.length() ; i++){
            char ch = magazine.charAt(i);
            mpp2.put(ch,mpp2.getOrDefault(ch,0) + 1);
        }
        for(char ch : mpp1.keySet()) {
            if(!mpp2.containsKey(ch)) {
                return false;
            }

            if(mpp2.get(ch) < mpp1.get(ch)) {
                return false;
            }
        }
        return true;
    }
}