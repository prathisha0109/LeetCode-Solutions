int accountBalanceAfterPurchase(int purchaseAmount) {
    int RemainingAmount=100-purchaseAmount;
    int  rem=RemainingAmount%10;
    if(rem<=5){
        return (RemainingAmount/10)*10;
    }else{
    return (((RemainingAmount/10)+1)*10);}
    }