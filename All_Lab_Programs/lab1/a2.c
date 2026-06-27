#include "stdio.h"
void main()
{
    int n,i,sum=0;
    printf("enter number : ");
    scanf("%d", &n);

    for(i=1;n != 0;i++){
        sum = sum + (n%10);
        n = n/10;
    }
    printf("sum of digits is : %d", sum);
}