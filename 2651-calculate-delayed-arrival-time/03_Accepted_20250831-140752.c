int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
   int time=arrivalTime+delayedTime;
 return (time%24);
}
//another method return (t%24)