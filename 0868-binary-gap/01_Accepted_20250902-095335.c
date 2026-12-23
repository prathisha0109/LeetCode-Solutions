int binaryGap(int n) {
    int Max_Gap =0,last = -1;
    int first=0;
    while(n!=0){
        int bit=n&1;
        if(bit==1){
            if(last==-1){
                last=first;
            }else{
                int gap=first-last;
               Max_Gap=Max_Gap<gap?gap:Max_Gap;
                last=first;
            }
        }
        n=n>>1;
        first++;
    }
    return Max_Gap;
}