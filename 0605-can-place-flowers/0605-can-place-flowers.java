class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        for(int i = 0;i<flowerbed.length;i++){

            if(n == 0){
                return true;
            }

            if(flowerbed[i] == 0){
                boolean leftKhali = i > 0 ? flowerbed[i-1] == 0 : true;
                boolean rightKhali = i < flowerbed.length-1 ? flowerbed[i+1] == 0 : true;

                if(leftKhali && rightKhali){
                    flowerbed[i] = 1;
                    n--;
                }
            }
        }

        return n == 0;
    }
}