class Solution {
    public boolean checkIfPangram(String sentence) {
      if(sentence.length()<26){
        return false;
      }  

      int[] cnt=new int[26];
      for(int i=0;i<sentence.length();i++){
        char c=sentence.charAt(i);
        cnt[c-'a']++;
      }

      for(int i=0;i<26;i++){
        if(cnt[i]<1){
            return false;
        }
      }
      return true;
    }
}