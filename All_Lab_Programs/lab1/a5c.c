#include "stdio.h"
void main()
{
    int i,j;
    char arr[100] = "darshan";

    for(i=1;i<= 7;i++){
        for(j=1;j<=7-i;j++){
            printf(" ");
        }
        for(j=0;j<i;j++){
            printf("%c ",arr[j]);
        }
        printf("\n");
    }
}