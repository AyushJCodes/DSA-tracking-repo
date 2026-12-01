class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;
        if(n < 3){
            return false;
        }

        int i=0;
        // Climbing up
        while((i+1 < n) && arr[i] < arr[i+1]){
            i++;
        }

        //Peak cannot be start or end
        if(i == 0 || i == n-1){
            return false;
        }

        // Climbing down
        while((i+1 < n) && arr[i] > arr[i+1]){
            i++;
        }

        // Valid if reached end
        return i == n-1;
    }
}