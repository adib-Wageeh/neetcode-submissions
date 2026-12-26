class Solution {
    public int characterReplacement(String s, int k) {
        int maxFrequency = 0;
        Map<Character,Integer> mappedChars = new HashMap<>(){};
        int start =0;

        for (int end = 0; end < s.length(); end++){
            Character curChar = s.charAt(end);
            mappedChars.merge(curChar, 1, Integer::sum);
            maxFrequency = Math.max(maxFrequency, mappedChars.get(curChar));

            if ((end - start + 1) - maxFrequency > k) {
                mappedChars.merge(s.charAt(start), -1, Integer::sum);
                start++;
            }
        }
        return s.length() - start;
    }
}
