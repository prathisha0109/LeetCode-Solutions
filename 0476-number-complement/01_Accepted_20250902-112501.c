int findComplement(int num) {
    int temp=num;
    int x=0;
    while(num!=0){
         x=x<<1;
        x=x|1;
        num=num>>1;
    }
    return temp^x;
}