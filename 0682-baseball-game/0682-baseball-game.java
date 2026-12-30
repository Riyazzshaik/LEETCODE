class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < operations.length; i++) {
            String c = operations[i];

            if (c.equals("+")) {
                int last = st.pop();
                int secondLast = st.peek();
                st.push(last);                  
                st.push(last + secondLast);     
            }
            else if (c.equals("C")) {
                st.pop();
            }
            else if (c.equals("D")) {
                st.push(st.peek() * 2);
            }
            else {
                st.push(Integer.parseInt(c));  
            }
        }

        int sum = 0;
        for (int score : st) {
            sum += score;
        }
        return sum;
    }
}