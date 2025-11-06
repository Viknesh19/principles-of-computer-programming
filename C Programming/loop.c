//Write a for loop to store the integers from 0 to 99 in an array. Then, use a while loop to parse the array for integers that are divisible by 5. Print the numbers that are divisible by 5 in the while loop.


#include <stdio.h>

int main()
{
    int integers[100];
    int i;

    // using for loop to store the integers in an array
    printf("\nThe array :\n" );
    for (i=0; i<100; ++i)
    {
        integers[i]=i;
        printf("%d, ", integers[i]);
    }

    //using while loop to parse the array that are %5
    i=0;
    while (i<100)
    {
        printf("\nThe integers that divisible by 5 is : \n");
        for (i = 0; i < 100; ++i)
        {
            if(integers[i] % 5 == 0 && integers[i] != 0)
            {
                printf("%d\n", integers[i]);
            }
        }
        
    }
    
    return 0;
}


