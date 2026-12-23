int firstUniqChar(char* s) {
if(strlen(s)==1)return 0;
for(int i=0;i<strlen(s);i++){
    int unique=0;
    for(int j=0;j<strlen(s);j++){
        if(s[i]==s[j] && i!=j){
            unique=1;
            break;
        }
    }
    if(unique==0)return i;
}
return -1;
}