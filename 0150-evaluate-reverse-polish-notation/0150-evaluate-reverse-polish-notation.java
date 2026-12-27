class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String val : tokens) {
            if (val.equals("+") || val.equals("*") || val.equals("/") || val.equals("-")) {
                int first = st.pop();
                int second = st.pop();
                int res = 0;

                if (val.equals("+")) {
                    res = first + second;
                } else if (val.equals("-")) {
                    res = second - first;
                } else if (val.equals("/")) {
                    res = second / first;
                } else {
                    res = first * second;
                }
                st.push(res);

            } else {
                st.push(Integer.parseInt(val));
            }
        }
        return st.pop();
    }
}