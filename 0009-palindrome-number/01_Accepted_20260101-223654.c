bool isPalindrome(int x) {
    int temp = x;
    double rev =0;
    while(x>0){
        double rem = x%10;
        rev=((rev*10)+rem);
        x=x/10;}
        if(temp==rev){
        return true;
        }else{
           return false;
        }
}
