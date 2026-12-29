class Solution {
    public String makeSmallestPalindrome(String s) {
      char[] c=s.toCharArray();
      int start=0,end=c.length-1;
      while (start<=end){
        if(c[start]!=c[end]){
            char temp=(char)Math.min(c[start],c[end]);
            c[start]=temp;
            c[end]=temp;
        }
        start++;
        end--;
      }  
      return new String(c);
    }
}