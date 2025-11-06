//The following image shows a small 3-bit image. The numbers are the intensity levels of the pixels. Write a C program that uses a nested for loop to examine each pixel for binarization: if the intensity level is larger than 3, convert the intensity level to 7, else convert it to 0. Use a two-dimensional array to store the image. The array needs to be passed to a function that performs the binarization.

#include <stdio.h>

void binary(int image[5][5], int row, int col);

int main()
{
    int image[5][5] = {{1, 3, 3, 4, 4}, {2, 2, 4, 5, 4}, {1, 2, 4, 5, 6}, {0, 1, 4, 5, 7}, {0, 2, 3, 6, 7}};
    
    int i, j;
    int row, col;

    row = 5;
    col = 5;

    printf("Image :\n");
    for (i = 0; i < row; ++i)
    {
        for (j = 0; j < col; ++j)
        {
            printf("%d", image[i][j]);
        }
        printf("\n");
    }
    
    // binarization

    // for (int i = 0; i < row; ++i)
    // {
    //     for (int j = 0; j < col; ++j)
    //     {
    //         if image[i][j] > 3
    //         {
    //             image[i][j] = 7;
    //         }
    //         else
    //         {
    //             image[i][j] = 0;
    //         }
    //     }
        
    // }
    // 
    binary(image, row, col);

    printf("Final Image :\n");
    for (i = 0; i < row; ++i)
    {
        for ( j = 0; j < col; ++j)
        {
            printf("%d", image[i][j]);
        }
        printf("\n");
    }
    
    return 0;
}

void binary(int image[5][5], int row, int col)
{   
    for (int i = 0; i < row; ++i)
    {
        for (int j = 0; j < col; ++j)
        {
            if (image[i][j] > 3)
            {
                image[i][j] = 7;
            }
            else
            {
                image[i][j] = 0;
            }
        }
        
    }
    
}
