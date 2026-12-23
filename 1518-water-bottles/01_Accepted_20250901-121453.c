int numWaterBottles(int NB, int NE) {
int drink = NB;
int empty = NB;
while(empty/NE>0){
    int new = empty/NE;
    int LE= empty%NE;
    drink+=new;
    empty=new+LE;
}
return drink;
}