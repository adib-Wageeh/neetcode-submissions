class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> mapS = new HashMap<>();
        Map<Character, Integer> mapT = new HashMap<>();
        if(s.length() != t.length()) return false;

        for(int i = 0 ; i < s.length() ; i++){
            char c = s.charAt(i);
            if(mapS.containsKey(c)){
                int x = mapS.get(c);
                mapS.put(c, x+1);
                continue;
            }
            mapS.put(c, 1);
        }

        for(int i = 0 ; i < t.length() ; i++){
            char c = t.charAt(i);
            if(mapT.containsKey(c)){
                int x = mapT.get(c);
                mapT.put(c, x+1);
                continue;
            }
            mapT.put(c, 1);
        }


        for (Map.Entry<Character, Integer> entry : mapS.entrySet()) {
            char key = entry.getKey();
            int value = entry.getValue();
            if(mapT.containsKey(key)){
                int x = mapT.get(key);
                if(x != value) return false;
                continue;
            }else{
                return false;
            }
        }


        return true;
    }
}
