class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        backtrack(ans,s,curr,0);
        return ans; 
    }
    public void backtrack(List<List<String>> ans ,String s,List<String> curr,int start){
        //base condition
        if(start==s.length()){
            ans.add(new ArrayList<>(curr));
            return;
        }
        for(int i=start;i<s.length();i++){
            if(isPalindrome(s,start,i)){
                curr.add(s.substring(start,i+1));
                backtrack(ans,s,curr,i+1);
                 curr.remove(curr.size()-1);
            }
            }
        }

        public static boolean isPalindrome(String s,int left,int right){
            while(left<right){
                if(s.charAt(left)!=s.charAt(right)){
                    return false;

                }
                left++;
                right--;
            
        }
        return true;







    }
}