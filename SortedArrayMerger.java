
// Class to merge two sorted arrays into a single sorted array.

public final class SortedArrayMerger {

    
     //Main method to demonstrate merging of two sorted arrays.
    
    public static void main(String[] args) {

        // First sorted input array
        int[] a = {1, 3, 5};

        // Second sorted input array
        int[] b = {2, 4, 6};

        // Merge both arrays
        int[] result = merge(a, b);

        // Print merged sorted array
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    /**
     * Merges two sorted integer arrays into one sorted array.
     *
     * @param a first sorted array
     * @param b second sorted array
     * @return merged sorted array
     * @throws IllegalArgumentException if either array is null
     */
    public static int[] merge(int[] a, int[] b) {

        // Validate input arrays
        if (a == null || b == null) {
            throw new IllegalArgumentException("Input arrays must not be null");
        }

        // Create result array large enough to hold both input arrays
        int[] result = new int[a.length + b.length];

        // Index pointers for array a, array b, and result array
        int i = 0, j = 0, k = 0;

        // Compare elements from both arrays and copy the smaller one
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                // Copy element from array a and move pointer
                result[k++] = a[i++];
            } else {
                // Copy element from array b and move pointer
                result[k++] = b[j++];
            }
        }

        // Copy any remaining elements from array a
        while (i < a.length) {
            result[k++] = a[i++];
        }

        // Copy any remaining elements from array b
        while (j < b.length) {
            result[k++] = b[j++];
        }

        // Return the merged sorted array
        return result;
    }
}
