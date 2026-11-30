class Solution {
    public String mergeAlternately(String word1, String word2) {
        
        int s1=word1.length();
        int s2=word2.length();
        int i=0,j=0;
        StringBuilder s=new StringBuilder();

        while(i<s1 && j<s2){
            s.append(word1.charAt(i));
            s.append(word2.charAt(j));
            i++;
            j++;
        }
        while(i<s1){
            s.append(word1.charAt(i));
            i++;
        }
        while(j<s2){
            s.append(word2.charAt(j));
            j++;
        }
        return s.toString();

    }
}