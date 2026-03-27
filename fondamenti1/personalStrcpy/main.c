#include <stdio.h>
#include <stdlib.h>
#include <string.h>


void personalStrcpy(char *dest, const char *str2)
{   for(int i = 0; str2[i] != '\0'; i++)
    {   dest[i] = str2[i];
    }
}

int main(void)
{   char *string1 = malloc(18 * sizeof(char));
    char *string2 = malloc(18 * sizeof(char));

    personalStrcpy(string1, "Mi piace la pizza");
    printf("%s\n", string1);

    personalStrcpy(string2, string1);
    printf("%s\n", string2);

    

    free(string1);
    free(string2);

    return 0;
}