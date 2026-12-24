class Solution {

    public String encode(List<String> strs) {

        String encodedText = "";
        for(int i=0 ; i < strs.size() ; i++){
            encodedText += strs.get(i);
            encodedText += "→";
        }
        return encodedText;
    }

    public List<String> decode(String str) {

        List<String> decodedList = new ArrayList<>();
        String currentWord = "";
        for(int i=0; i < str.length() ; i++){
            char c = str.charAt(i);

            if(c == '→'){
                decodedList.add(currentWord);
                currentWord = "";
            }else{
                currentWord += c;
            }
        }
        return decodedList;
    }
}
