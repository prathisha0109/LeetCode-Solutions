int distanceTraveled(int mainTank, int additionalTank) {
    int tot=0;
    while(mainTank>= 5){
        mainTank-=5;
        tot+=50;
        if(additionalTank>=1){
            mainTank+=1;
            additionalTank-=1;
        }
    }
    return tot+(mainTank*10);
}