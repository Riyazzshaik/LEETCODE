class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();
        int totalShifts = 0;

        for (int i = arr.length - 1; i >= 0; i--) {
            totalShifts = (totalShifts + shifts[i]) % 26;
            arr[i] = (char) ('a' + (arr[i] - 'a' + totalShifts) % 26);
        }

        return new String(arr);
    }
}







/*
class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<shifts.length;j++){
                arr[i]=(char)(arr[i]+shifts[j]);
            }
        }
        return new String(arr);
    }
}
*/