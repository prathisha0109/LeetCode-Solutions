class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> a = new ArrayList<>();
        for(int i=left;i<=right;i++){
            int temp=i;
            boolean isvalid = true;
            while(temp!=0){
                int rem =temp %10;
                if(rem==0 || i%rem!=0){
                    isvalid =false;
                }
                temp=temp/10;
            }
            if(isvalid){
                a.add(i);
            }
        }
        return a;
    }
}