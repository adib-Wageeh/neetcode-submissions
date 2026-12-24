class Solution {
public List<List<String>> groupAnagrams(String[] strs) {

    Map<String,List<String>> map = new HashMap(){};

    for(int i =0; i < strs.length ; i++){
        char[] chars = strs[i].toCharArray();
        Arrays.sort(chars);
        String key = new String(chars);   // "eat", "tea", "ate" -> "aet"

        if (map.containsKey(key)) {
            map.get(key).add(strs[i]);
        } else {
            List<String> newList = new ArrayList<>();
            newList.add(strs[i]);
            map.put(key, newList);
        }
    }

    return new ArrayList<>(map.values());

}
}
