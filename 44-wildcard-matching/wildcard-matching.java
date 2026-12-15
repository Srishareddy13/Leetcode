class Solution {
    public boolean isMatch(String s, String p) {
        
        int i=0;
        int j=0;
        int index=-1;
        int match=0;
        while(i<s.length()){
            if(j<p.length()&& (s.charAt(i)==p.charAt(j)|| p.charAt(j)=='?')){
                i++;
                j++;
            }
            else if(j<p.length()&&p.charAt(j)=='*'){
                index=j;
                match=i;
                j++;
            }
            else if(index!=-1){
                match++;
                i=match;
                j=index+1;
            }
            else{
                return false;
            }
        }
        while(j<p.length()&&p.charAt(j)=='*'){
            j++;
        }
        return j==p.length();
    }
}