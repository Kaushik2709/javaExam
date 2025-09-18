// import java.util.Arrays;

// public class arrayDuplicate {
//     public static int sortedArray(int[] arr) {
//         Arrays.sort(arr);
//         int[] temp = new int[arr.length];
//         int j = 0;

//         for (int i = 0; i < arr.length -1; i++) {
//             if (arr[i] != arr[i + 1]) {
//                 temp[j++] = arr[i];
//             }

//         }

//         temp[j++] = arr[arr.length - 1];

//         for (int i = 0; i < j; i++) {
//             arr[i] = temp[i];
//         }

//         return j;
//     }

//     public static void main(String[] args) {
//         int arr[] = { 4, 2, 2, 8, 3, 3, 1, 4 };
//         int newLength = sortedArray(arr);

//         System.out.println("Sorted array : ");
//         for (int k = 0; k < newLength; k++) {
//             System.out.println(arr[k] + " ");
//         }

//     }
// }
import java.util.Arrays;

class sortedArray {
    public int[] arr;
    private int uniqueSize;

    public sortedArray(int[] arr) {
        this.arr = arr;
    }

    public int sortedArr() {
        Arrays.sort(arr);
        int[] temp = new int[arr.length];
        int j = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i];
            }
        }
        temp[j++] = arr[arr.length - 1];

        for (int i = 0; i < j; i++) {
            arr[i] = temp[i];
        }
        uniqueSize = j; // store count of unique elements
        return uniqueSize;
    }

    public void displayArr() {
        for (int i = 0; i < uniqueSize; i++) {
            System.out.println(arr[i]);
        }
    }
}

class ArraySorting {
    public static void main(String[] args) {
        int[] arr = { 2, 0, 2, 1, 5, 6, 8, 4, 4, 8 };
        System.out.println("Real array");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        System.out.println("Sorted unique array");
        sortedArray p1 = new sortedArray(arr);
        p1.sortedArr();
        p1.displayArr();
    }
}
