#include "utilita.h"

void mergeSort(int *array, int size);
void merge(int *leftArray, int leftArrayLenght, int *rightArray, int rightArrayLenght);


void mergeSort(int *array, int size)
{   if(size <= 1)
    {   exit(EXIT_SUCCESS);
    }
    int middleIndex = size/2;
    
}

void merge(int *leftArray, int leftArrayLenght, int *rightArray, int rightArrayLenght, int *array, int arrayLenght)
{   

}

int main(void)
{   int v[6] = {1, 3, 2, 12, 4, 8};
    
    for(int i = 0; i < 6; i++)
    {   printf("%d \n", v[i]);
    }

    mergeSort(v, 6);
}