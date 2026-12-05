class Solution {
    public String resultingString(String s) {
        Stack<Character> ss = new Stack<>();

        for(int i=0; i<s.length(); i++)  {

            if(!ss.isEmpty()) {
                
                int diff = Math.abs(ss.peek() - s.charAt(i));
                if(diff == 1 || diff == 25) {
                    ss.pop();
                    continue;
                }
            } 
            ss.push(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder();

        for(char ch : ss) {
            ans.append(ch);
        }

        return ans.toString(); 
        
    }
}