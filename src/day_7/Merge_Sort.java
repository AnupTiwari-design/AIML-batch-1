package day_7;

public class Merge_Sort {
    void mergesort(int arr[],int low,int high){

        //base cse
        if(low>=high){
            return;
        }
        int mid=(low+high)/2;
        mergesort(arr,low,mid);
        mergesort(arr,mid+1,high);
        merge(arr,low,mid,high);

    }
    void merge(int arr[],int low,int mid,int high){
        int[] temp = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int k = 0;
        // Compare both halves
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                temp[k] = arr[left];

                left++;

            } else {
                temp[k] = arr[right];
                right++;
            }
            k++;
        }
        // Remaining elements from left half
        while (left <= mid) {
            temp[k++] = arr[left++];

        }
        // Remaining elements from right half
        while (right <= high) {
            temp[k++] = arr[right++];
        }

        // Copy back to original array

        for (int i = low; i <= high; i++) {

            arr[i] = temp[i - low];

        }

    }

}


