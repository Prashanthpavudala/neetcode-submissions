class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String word : strs){
            String sort = sortString(word);
            if(map.containsKey(sort)){
                map.get(sort).add(word);
            }else{
                map.put(sort, new ArrayList<>(Arrays.asList(word)));
            }
        }

        List<List<String>> result = new ArrayList<>();
        for(List<String> groupAnagrams : map.values()){
            result.add(groupAnagrams);
        }
        return result;
    }

    public String sortString(String word){
        char[] arrChar = word.toCharArray();
        Arrays.sort(arrChar);
        return new String(arrChar);
    }
}
