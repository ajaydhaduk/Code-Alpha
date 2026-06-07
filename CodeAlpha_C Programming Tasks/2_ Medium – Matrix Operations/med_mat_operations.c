#include <stdio.h>

void readMatrix(int a[10][10], int r, int c) {
    for (int i = 0; i < r; i++)
        for (int j = 0; j < c; j++)
            scanf("%d", &a[i][j]);
}

void printMatrix(int a[10][10], int r, int c) {
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++)
            printf("%d ", a[i][j]);
        printf("\n");
    }
}

void addMatrix(int a[10][10], int b[10][10], int r, int c) {
    int sum[10][10];
    for (int i = 0; i < r; i++)
        for (int j = 0; j < c; j++)
            sum[i][j] = a[i][j] + b[i][j];

    printf("Matrix Addition:\n");
    printMatrix(sum, r, c);
}

void multiplyMatrix(int a[10][10], int b[10][10], int r1, int c1, int c2) {
    int mul[10][10] = {0};

    for (int i = 0; i < r1; i++)
        for (int j = 0; j < c2; j++)
            for (int k = 0; k < c1; k++)
                mul[i][j] += a[i][k] * b[k][j];

    printf("Matrix Multiplication:\n");
    printMatrix(mul, r1, c2);
}

void transposeMatrix(int a[10][10], int r, int c) {
    int t[10][10];
    for (int i = 0; i < r; i++)
        for (int j = 0; j < c; j++)
            t[j][i] = a[i][j];

    printf("Transpose of Matrix:\n");
    printMatrix(t, c, r);
}

int main() {
    int a[10][10], b[10][10];
    int r1, c1, r2, c2;

    printf("Enter rows and columns of Matrix A: ");
    scanf("%d %d", &r1, &c1);
    printf("Enter elements of Matrix A:\n");
    readMatrix(a, r1, c1);

    printf("Enter rows and columns of Matrix B: ");
    scanf("%d %d", &r2, &c2);
    printf("Enter elements of Matrix B:\n");
    readMatrix(b, r2, c2);

    if (r1 == r2 && c1 == c2)
        addMatrix(a, b, r1, c1);
    else
        printf("Addition not possible\n");

    if (c1 == r2)
        multiplyMatrix(a, b, r1, c1, c2);
    else
        printf("Multiplication not possible\n");

    transposeMatrix(a, r1, c1);

    return 0;
}
