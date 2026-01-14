package sorting_algo;

// Time Complexity 
// O(N^2)
public class SelectionSort {
    static void swap(int a[], int i, int j) {
        a[i] = a[i] ^ a[j];
        a[j] = a[i] ^ a[j];
        a[i] = a[i] ^ a[j];

    }

    static int findMin(int a[], int start) {
        int n = a.length;
        int minValue = start;
        for (int i = start; i < n; i++) {
            if (a[minValue] > a[i]) {
                minValue = i;
            }
        }
        System.err.println(minValue + "-------->" + a[minValue]);
        return minValue;
    }

    static void selectionSort(int a[]) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = findMin(a, i);
            swap(a, i, min);
        }
    }

    public static void main(String[] args) {
        int a[] = { 6, 4, 3, 7, 1, 0, 3, 2 };
        selectionSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }

}
