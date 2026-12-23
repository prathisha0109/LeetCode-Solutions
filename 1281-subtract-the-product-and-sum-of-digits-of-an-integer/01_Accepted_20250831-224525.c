int subtractProductAndSum(int n) {
    
     int sum = 0;
    int prd = 1;

    while(n != 0){
        int digit = n % 10; // last digit
        sum += digit;       // add to sum
        prd *= digit;       // multiply to product
        n = n / 10;         // remove last digit
    }

    return prd - sum;
}