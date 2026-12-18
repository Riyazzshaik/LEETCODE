class Solution {
    public int beautySum(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            int[] freq=new int[26];
            for(int j=i;j<s.length();j++){
                char c=s.charAt(j);
                freq[c-'a']++;
                
                int low=Integer.MAX_VALUE;
                int high=0;
                for(int k=0;k<26;k++){
                    if(freq[k]>0){
                        low=Math.min(low,freq[k]);
                        high=Math.max(high,freq[k]);
                    }
                }
                count+=high-low;
            }
           
        }
        return count;
    }

}