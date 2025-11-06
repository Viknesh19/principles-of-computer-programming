//Write a function to determine the number of real solutions of a quadratic equation. Test your function using a client program that prompts the user to key in the coefficients of the equation. Use if-else statements in your client program.

#include <stdio.h>

int quadratic(int a,int b, int c);
int main()
{
    int a, b, c;

    printf("Enter the coefficients of the quadratic equation (ax^2 + bx + c):\n");

    printf("Key in a: ");
    scanf("%d", &a);

    printf("Key in b: ");
    scanf("%d", &b);

    printf("Key in c: ");
    scanf("%d", &c);

    float result = quadratic(a, b, c);

    printf("The determinant is %.2f\n", result);

    if (result == 0){
        printf("The quadratic function has two equal roots\n");
    }
    else if (result > 0){
        printf("The quadratic function has two different roots\n");
    }
    else{
        printf("The quadratic function has no real roots\n");
    }
    
    return 0;
}

int quadratic(int a, int b, int c)
{
    return (float)(b*b - 4*a*c);
}
