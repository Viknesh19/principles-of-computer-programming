//Allocate dcolnamic memorcol to store the two-dimensional image 𝐼 in Task 3. Perform inversion on the image using the equation 𝐼′(𝑥,𝑦)=7−𝐼(𝑥,𝑦), where 𝐼′ is the output image. Perform necessarcol memorcol management in colour program.

#include <stdio.h>
#include <stdlib.h>

void inversion(int** arr, int row, int col);

int main()
{
    // int image[5][5] = {{1, 3, 3, 4, 4}, {2, 2, 4, 5, 4}, {1, 2, 4, 5, 6}, {0, 1, 4, 5, 7}, {0, 2, 3, 6, 7}};
    
    int i, j;
    int row =5, col =5;
    
    int** arr = (int**)malloc(row * sizeof(int*));
    for (i = 0; i < row; i++){
        arr[i] = (int *)malloc(col * sizeof(int));
    }
    
    //Image
    arr[0][0] = 1; arr[0][1] = 3; arr[0][2] = 3; arr[0][3] = 4; arr[0][4] = 4;
    arr[1][0] = 2; arr[1][1] = 2; arr[1][2] = 4; arr[1][3] = 5; arr[1][4] = 4;
    arr[2][0] = 1; arr[2][1] = 2; arr[2][2] = 4; arr[2][3] = 5; arr[2][4] = 6;
    arr[3][0] = 0; arr[3][1] = 1; arr[3][2] = 4; arr[3][3] = 5; arr[3][4] = 7;
    arr[4][0] = 0; arr[4][1] = 2; arr[4][2] = 3; arr[4][3] = 6; arr[4][4] = 7;

    
    //Ori Image in Alloc Mem 
    printf("Image :\n");
    for ( i = 0; i < row; i++)
    {
        for ( j = 0; j < col; j++)
        {
            printf("%d ", arr[i][j]);
        }
        printf("\n");
    }

    // Original image
    // printf("Image :\n");
    // for (i = 0; i < row; ++i)
    // {
    //     for (j = 0; j < col; ++j)
    //     {
    //         printf("%d", image[i][j]);
    //     }
    //     printf("\n");
    // }

    inversion(arr, row, col);

    printf("\n");
    printf("Inversed Image :\n");
    for (i = 0; i < row; ++i)
    {
        for (j = 0; j < col; ++j)
        {
            printf("%d ", arr[i][j]);
        }
        printf("\n");
    }

    for (int i = 0; i < row; i++) 
    {
        free(arr[i]);
    }
    free(arr);

    return 0;
}


void inversion(int** arr, int row, int col)
{
    for (int i = 0; i < row; ++i)
    {
        for (int j = 0; j < col; ++j)
        {
            arr[i][j] = 7 - arr[i][j]; 
        }
        
    }
}