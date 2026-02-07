import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertThrows;

import junit.framework.Test;

/**
 * Unit tests for the SortedArrayMerger class.
 */
public class SortedArrayMergerTest {

    /**
     * Tests merging two non-empty sorted arrays.
     */
    @org.junit.Test
    public void merge_twoNonEmptySortedArrays() {

        // Input sorted arrays
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};

        // Perform merge operation
        int[] result = SortedArrayMerger.merge(a, b);

        // Verify merged array is sorted correctly
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, result);
    }

    /**
     * Tests merging when the first array is empty.
     */
    @org.junit.Test
    public void merge_firstArrayEmpty() {

        // First array is empty
        int[] a = {};
        int[] b = {1, 2, 3};

        int[] result = SortedArrayMerger.merge(a, b);

        // Result should match the second array
        assertArrayEquals(new int[]{1, 2, 3}, result);
    }

    /**
     * Tests merging when the second array is empty.
     */
    @org.junit.Test
    public void merge_secondArrayEmpty() {

        int[] a = {1, 2, 3};
        int[] b = {};

        int[] result = SortedArrayMerger.merge(a, b);

        // Result should match the first array
        assertArrayEquals(new int[]{1, 2, 3}, result);
    }

    /**
     * Tests merging arrays containing duplicate values.
     */
    @org.junit.Test
    public void merge_arraysWithDuplicates() {

        int[] a = {1, 2, 2};
        int[] b = {2, 2, 3};

        int[] result = SortedArrayMerger.merge(a, b);

        // Duplicates should be preserved in sorted order
        assertArrayEquals(new int[]{1, 2, 2, 2, 2, 3}, result);
    }

    /**
     * Tests merging arrays that contain negative numbers.
     */
    @org.junit.Test
    public void merge_arraysWithNegativeNumbers() {

        int[] a = {-5, -1, 3};
        int[] b = {-2, 0, 4};

        int[] result = SortedArrayMerger.merge(a, b);

        // Verify correct ordering with negative values
        assertArrayEquals(new int[]{-5, -2, -1, 0, 3, 4}, result);
    }

    /**
     * Tests behavior when a null array is passed as input.
     */
    @org.junit.Test
    public void merge_nullArray_throwsException() {

        // Expect IllegalArgumentException when input array is null
        assertThrows(IllegalArgumentException.class,
                () -> SortedArrayMerger.merge(null, new int[]{1, 2}));
    }
}
