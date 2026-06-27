#include "stdio.h"
void main()
{
    int i,j,n;
    printf("enter no. of rows : ");
    scanf("%d",&n);

    for(i=0;i<n;i++){
        for(j=0;j<i;j++){
            printf(" ");
        }
        for(j=0;j<n-i;j++){
            if(i%2 == 0){
                printf("* ");
            }
            else{
                printf("# ");
            }
        }
        printf("\n");
    }
}