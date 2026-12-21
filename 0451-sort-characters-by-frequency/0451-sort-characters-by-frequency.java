import java.util.*;

class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        char[] arr = s.toCharArray();

      
        for (char c : arr) {
            freq[c]++;
        }

        List<Character> chars = new ArrayList<>();
        for (int c = 0; c < 128; c++) {
            if (freq[c] > 0) {
                chars.add((char) c);
            }
        }

        chars.sort((a, b) -> Integer.compare(freq[b], freq[a]));

        int idx = 0;
        for (char c : chars) {
            for (int k = 0; k < freq[c]; k++) {
                arr[idx] = c;
                 idx++;
            }
        }

        return new String(arr);
    }
}