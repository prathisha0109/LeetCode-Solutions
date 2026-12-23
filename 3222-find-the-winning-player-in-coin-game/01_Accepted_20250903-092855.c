char* winningPlayer(int x, int y) {
    int a=y/4;
    int b=(x<a?x:a);
    if(b%2==0){
        return "Bob";
    }else{
        return "Alice";
    }
}