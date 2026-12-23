uint32_t reverseBits(int n) {
    uint32_t rev = 0;
    for(int i =0;i<32;i++){
        int last_bit=n&1;
        rev=rev<<1;
        rev=rev|last_bit;
        n=n>>1;
    }
    return rev;
}