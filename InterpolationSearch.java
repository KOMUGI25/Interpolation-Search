import java.util.Scanner;

public class InterpolationSearch {

    // Function to perform Interpolation Search
    public static int interpolationSearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && key >= arr[low] && key <= arr[high]) {

            // If there is only one element
            if (low == high) {
                if (arr[low] == key)
                    return low;
                return -1;
            }

            // Estimate the probable position
            int pos = low + ((key - arr[low]) * (high - low))
                    / (arr[high] - arr[low]);

            // Check if the estimated position has the key
            if (arr[pos] == key) {
                return pos;
            }

            // Search in the right part
            if (arr[pos] < key) {
                low = pos + 1;
            }
            // Search in the left part
            else {
                high = pos - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements in sorted order:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int key = sc.nextInt();

        int result = interpolationSearch(arr, key);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found.");
        }

        sc.close();
    }
}