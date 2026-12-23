
int countPrimes(int n){
    bool* arr = malloc(sizeof(int)*(n+1));
    memset(arr, true,sizeof(int)*(n+1));
    for(int i=2;i*i<n;i++){
        if(arr[i]){
            for(int j=i*i;j<=n;j+=i){
                arr[j]=false;
            }
        }
    }
    int count =0;
    for(int i=2;i<n;i++){
        if(arr[i])
        count++;
    }
    free(arr);
    return count;
}

    