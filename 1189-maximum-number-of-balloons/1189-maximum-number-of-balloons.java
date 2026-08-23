class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        String word = "balloon";

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }
        int result = Integer.MAX_VALUE;
        for(char ch : map1.keySet()){
            int count = map2.getOrDefault(ch, 0) / map1.get(ch);
            result = Math.min(count,result);
        }
        return result;

    }
}