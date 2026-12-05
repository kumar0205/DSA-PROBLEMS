class Solution {
    public String resultingString(String s) {
        if (s == "") return "";
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if (st.isEmpty())
                st.push(s.charAt(i));
            else {
                char c = s.charAt(i);
                int diff = Math.abs(st.peek() - c) ;
                if ((diff== 1) || diff == 25) {
                    st.pop();
                }
                else st.push(s.charAt(i));
            }

        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.removeLast());
        }
        return ans.toString();
    }
}