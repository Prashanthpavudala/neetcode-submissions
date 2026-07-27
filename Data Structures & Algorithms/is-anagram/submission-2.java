class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for(Character ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        for(Character chx : t.toCharArray()){
            if(!map.containsKey(chx)){
                return false;
            }
            map.put(chx, map.get(chx)-1);
            if(map.get(chx)==0){
                map.remove(chx);
            }
        }
        return map.isEmpty();
    }
}
