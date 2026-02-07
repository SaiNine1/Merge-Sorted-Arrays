package MergeSort;

public class MergeSortedArrays {

    /**
     * Merges two sorted integer arrays into one sorted array.
     *
     * @param arr1 First sorted array
     * @param arr2 Second sorted array
     * @return A new sorted array containing all elements from arr1 and arr2
     */
    public static int[] merge(int[] arr1, int[] arr2) {

        int n1 = arr1.length;
        int n2 = arr2.length;

        int[] result = new int[n1 + n2];

        int i = 0;  // pointer for arr1
        int j = 0;  // pointer for arr2
        int k = 0;  // pointer for result

        // Compare elements and insert smaller one into result
        while (i < n1 && j < n2) {

            if (arr1[i] <= arr2[j]) {
                result[k] = arr1[i];
                i++;
            } else {
                result[k] = arr2[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements of arr1 (if any)
        while (i < n1) {
            result[k] = arr1[i];
            i++;
            k++;
        }

        // Copy remaining elements of arr2 (if any)
        while (j < n2) {
            result[k] = arr2[j];
            j++;
            k++;
        }

        return result;
    }
}
