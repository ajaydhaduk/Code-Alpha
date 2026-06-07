#include <stdio.h>

int main() {
    int n, i;
    float grade, credit;
    float totalCredits = 0, totalGradePoints = 0;

    printf("Enter number of courses: ");
    scanf("%d", &n);

    for (i = 1; i <= n; i++) {
        printf("\nCourse %d\n", i);
        printf("Enter grade point: ");
        scanf("%f", &grade);
        printf("Enter credit hours: ");
        scanf("%f", &credit);

        totalCredits += credit;
        totalGradePoints += grade * credit;
    }

    float cgpa = totalGradePoints / totalCredits;

    printf("\nTotal Credits = %.2f", totalCredits);
    printf("\nTotal Grade Points = %.2f", totalGradePoints);
    printf("\nFinal CGPA = %.2f\n", cgpa);

    return 0;
}
