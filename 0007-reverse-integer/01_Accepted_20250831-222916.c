int reverse(int x){
 int rev = 0;
    while (x != 0) {
        int rem = x % 10;   // take last digit
        x = x / 10;         // remove last digit
        
        // check for overflow before multiplying
        if (rev > INT_MAX/10 || (rev == INT_MAX/10 && rem > 7)) return 0;
        if (rev < INT_MIN/10 || (rev == INT_MIN/10 && rem < -8)) return 0;
        
        rev = rev * 10 + rem;  // append digit
    }
    return rev;
}