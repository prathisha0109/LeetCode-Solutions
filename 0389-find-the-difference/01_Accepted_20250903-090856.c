char findTheDifference(char* s, char* t) {
    int tot=0;
    int sum=0;
for(int i=0;s[i]!='\0';i++){
    sum+=s[i];
}
for(int j=0;t[j]!='\0';j++){
    tot+=t[j];
}
return tot-sum;
}