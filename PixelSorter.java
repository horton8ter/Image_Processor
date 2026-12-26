import java.util.Random;
public class PixelSorter {
    // Recursive QuickSort function
	private static final Random rand = new Random();
    /*public static void quickSort(Pixel[] arr, int low, int high) {
        if (low < high) {
            // Find the pivot index such that elements are correctly partitioned
            int pivotIndex = partition(arr, low, high);

            // Recursively sort elements before and after the partition
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }*/

    // Partition method using the last element as the pivot
    /*private static int partition(Pixel[] arr, int low, int high) {
    	int randomIdx = low + (int)(Math.random() * (high - low + 1));
    	Pixel temp = arr[randomIdx];
    	arr[randomIdx] = arr[high];
    	arr[high] = temp;
        Pixel pivot = arr[high]; 
        int i = (low - 1); // Index of the smaller element

        for (int j = low; j < high; j++) {
            // If the current element is smaller than or equal to the pivot
            if (arr[j].compareTo(pivot)>1) {
                i++;
                // Swap arr[i] and arr[j]
                swap(arr, i, j);
            }
        }

        // Swap the pivot element with the element at i + 1
        swap(arr, i + 1, high);

        return i + 1; // Return the fixed position of the pivot
    }*/
    public static void quickSort(Pixel[] arr, int low, int high) {
        if (low >= high) {
            return; // Base case
        }

        // 1. Randomized Pivot Selection to handle sorted/reverse data
        int pivotIdx = rand.nextInt(high - low + 1) + low;
        swap(arr, low, pivotIdx); // Move pivot to the beginning
        
        Pixel pivot = arr[low];
        
        // 2. Three-way partitioning pointers
        int lt = low;  // arr[low...lt-1] will be < pivot
        int gt = high; // arr[gt+1...high] will be > pivot
        int i = low + 1; // arr[lt...i-1] will be == pivot

        while (i <= gt) {
            if (arr[i].compareTo(pivot)>0) {
                swap(arr, lt, i);
                lt++;
                i++;
            } else if (arr[i].compareTo(pivot)<0) {
                swap(arr, i, gt);
                gt--;
                // Do NOT increment i here; we must evaluate the swapped element
            } else {
                i++; // Element is equal to pivot, just move forward
            }
        }

        // 3. Recursive calls completely skip all elements equal to the pivot
        quickSort(arr, low, lt - 1);
        quickSort(arr, gt + 1, high);
    }

    // Helper method to swap two elements in an array
    private static void swap(Pixel[] arr, int i, int j) {
        Pixel temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

