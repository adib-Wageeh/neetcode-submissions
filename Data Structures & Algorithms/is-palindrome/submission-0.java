class Solution {
    public boolean isPalindrome(String s) {
        
        for(int start = 0,end = s.length()-1 ; start < end ;){
            Character startChar = Character.toLowerCase(s.charAt(start));
            Character endChar = Character.toLowerCase(s.charAt(end));
            if (Character.isLetterOrDigit(startChar) == false) {
                start +=1;
                continue;
            }
            if (Character.isLetterOrDigit(endChar) == false) {
                end -=1;
                continue;
            }
            if(startChar == endChar){
                start +=1;
                end -=1;
                continue;
            }
            return false;
        }
        return true;
    }
}
