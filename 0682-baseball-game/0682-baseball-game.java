class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st = new Stack();
        for (String val : op) {
            if (val.equals("C")) {
                st.pop();
            } 

            else if (val.equals("D")) {
             st.push(st.peek() * 2);
            }

            else if (val.equals("+")) {
                int a = st.pop();
                int b = st.peek();

                st.push(a);
                st.push(a + b);
            }
             else {
                st.push(Integer.parseInt(val));

            }

        }
        int sum = 0;
        for (int num : st) {
            sum += num;
        }
        return sum;

    }
}