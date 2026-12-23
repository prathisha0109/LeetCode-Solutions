char* largestOddNumber(char* num) {
    int s=strlen(num);
    for(int i=s;i>=0;i--)
    {if(num[i]%2==1){
        num[i+1]='\0';
        return num;
    }

    }
    return "";
}