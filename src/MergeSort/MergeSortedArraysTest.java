package MergeSort;
import static org.junit.Assert.*;
import org.junit.Test;

public class MergeSortedArraysTest {
    @Test
    public void testMerge() {
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};
        int[] expected = {1, 2, 3, 4, 5, 6};
        assertArrayEquals(expected, MergeSortedArrays.merge(arr1, arr2));
    }

    @Test
    public void testMergeWithEmptyArray() {
        int[] arr1 = {};
        int[] arr2 = {1, 2, 3};
        int[] expected = {1, 2, 3};
        assertArrayEquals(expected, MergeSortedArrays.merge(arr1, arr2));
    }

    @Test
    public void testMergeWithDuplicates() {
        int[] arr1 = {1, 2, 2};
        int[] arr2 = {2, 3};
        int[] expected = {1, 2, 2, 2, 3};
        assertArrayEquals(expected, MergeSortedArrays.merge(arr1, arr2));
    }
}
