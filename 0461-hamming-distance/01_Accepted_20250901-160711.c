int hammingDistance(int x, int y) {
    int c=0;
    int z=x^y;
    while(z!=0){
        if(z&1==1){
            c++;
        }
        z=z>>1;
    }
    return c;
}