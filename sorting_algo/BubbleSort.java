package sorting_algo;

// Time Complexity 
// O(n^2)
public class BubbleSort {
    static void swap(int a[], int i, int j) {
        a[i] = a[i] ^ a[j];
        a[j] = a[i] ^ a[j];
        a[i] = a[i] ^ a[j];

    }

    static void bubbleSosrt(int a[]) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            for (int index = 0; index < n - 1; index++) {
                if (a[index] > a[index + 1]) {
                    swap(a, index, index + 1);
                }
            }
        }

    }

    public static void main(String[] args) {
        int a[] = { 6, 4, 3, 7, 1, 0, 3, 2 };
        bubbleSosrt(a);
        for (int i : a) {
            System.out.print(i + " ");
        }

    }
}
