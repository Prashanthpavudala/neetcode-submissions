class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for(Character ch : s.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)+1);
            }else{
                map.put(ch, 1);
            }
        }
        for(Character chx : t.toCharArray()){
            if(map.containsKey(chx)){
                if(map.get(chx)==1){
                    map.remove(chx);
                }else{
                    map.put(chx, map.get(chx)-1);
                }
            }else{
                return false;
            }
        }
        if(map.size()==0){
            return true;
        }
        return false;
    }
}
