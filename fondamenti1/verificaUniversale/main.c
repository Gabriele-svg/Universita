#include <stdio.h>
#include <stdbool.h>

int main(void){
    int nums[5];
    bool trovatoDiverso = false;
    int numDiverso;
    for(int i = 0; i < 5; i++){
        scanf("%d", &nums[i]);
    }
    for(int j = 0; !trovatoDiverso; j++){
        if(nums[j]!=0){
            trovatoDiverso = !trovatoDiverso;
            numDiverso = nums[j];
            printf("Il numero diverso da 0 e': %d", numDiverso);
        }
    }

    return 0;
}