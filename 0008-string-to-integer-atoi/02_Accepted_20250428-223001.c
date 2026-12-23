int myAtoi(char* s) {
    while(*s==' '){
        s++;
    }
int sign=1;
if(*s=='-'||*s=='+'){
    sign=(*s=='-')?-1:1;
    s++;
}
long result=0;
while(isdigit(*s)){
    result=result*10+(*s-'0');
    if(sign * result <INT_MIN)return INT_MIN;
    if(sign * result >INT_MAX)return INT_MAX;
    s++;
}
 return (int)(sign * result);  
}