#include "utilita.h"

void stampaSenzaDuplicati(int *array, int numElementi)
{   for(int i = 0; i < numElementi; i++)
    {   bool giaVisto = false;
        for(int j = 0; j < 1 && !giaVisto; j++)
        {   if(array[i] == array[j])
            {   giaVisto = true;
            }
        }
        if(!giaVisto)
        {   printf("%d\n", array[i]);
        }
    }
}

int main(void)
{

}