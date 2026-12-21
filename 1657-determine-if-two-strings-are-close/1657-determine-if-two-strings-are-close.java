import java.util.Arrays;

class Solution {
    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        char[] arr1 = word1.toCharArray();
        char[] arr = word2.toCharArray();
        int n = arr.length;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        
       for(int i=0;i<n;i++){
            freq1[arr1[i] - 'a']++;
            freq2[arr[i] - 'a']++;
            
        }

       
        for(int i=0;i<26;i++) {
            if ((freq1[i] == 0) != (freq2[i] == 0)) {
                return false;
            }
        }

        
        Arrays.sort(freq1);
        Arrays.sort(freq2);
        return Arrays.equals(freq1, freq2);
    }
}