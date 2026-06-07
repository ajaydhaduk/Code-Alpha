#include <stdio.h>
#include <string.h>

struct User {
    char username[50];
    char password[50];
};

void registerUser() {
    struct User u, temp;
    FILE *fp;

    printf("Enter username: ");
    scanf("%s", u.username);
    printf("Enter password: ");
    scanf("%s", u.password);

    fp = fopen("users.txt", "a+");

    while (fread(&temp, sizeof(temp), 1, fp)) {
        if (strcmp(temp.username, u.username) == 0) {
            printf("Username already exists!\n");
            fclose(fp);
            return;
        }
    }

    fwrite(&u, sizeof(u), 1, fp);
    fclose(fp);
    printf("Registration successful!\n");
}

void loginUser() {
    struct User u, temp;
    FILE *fp;
    int found = 0;

    printf("Enter username: ");
    scanf("%s", u.username);
    printf("Enter password: ");
    scanf("%s", u.password);

    fp = fopen("users.txt", "r");

    while (fread(&temp, sizeof(temp), 1, fp)) {
        if (strcmp(temp.username, u.username) == 0 &&
            strcmp(temp.password, u.password) == 0) {
            found = 1;
            break;
        }
    }

    fclose(fp);

    if (found)
        printf("Login successful!\n");
    else
        printf("Invalid username or password!\n");
}

int main() {
    int choice;

    printf("1. Register\n2. Login\nEnter choice: ");
    scanf("%d", &choice);

    switch (choice) {
        case 1:
            registerUser();
            break;
        case 2:
            loginUser();
            break;
        default:
            printf("Invalid choice");
    }

    return 0;
}
