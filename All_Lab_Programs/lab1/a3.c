#include "stdio.h"
void main()
{
    int n,i,sum=0;
    printf("enter size of array : ");
    scanf("%d", &n);

    int arr[n];
    for(i=0;i<n;i++){
        printf("enter number : ");
        scanf("%d", &arr[i]);
    }

    for(i=0;i<n;i++){
        if(arr[i] % 2 == 0){
            sum = sum + arr[i];
        }
    }
    printf("sum of even numbers is : %d", sum);
}