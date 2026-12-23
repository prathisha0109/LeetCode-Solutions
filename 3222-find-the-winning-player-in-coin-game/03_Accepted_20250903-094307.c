char* winningPlayer(int x, int y) {
 int turn=1;
 while(x>=1 && y>=4){
    x-=1;
    y-=4;
    turn++;
 }
 return (turn%2==0)?"Alice":"Bob";
}