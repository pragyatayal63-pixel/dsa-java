public class BinarySearch {
    public static void main(String args[]) {

        int arr[] = {2, 4, 6, 9, 11, 12, 14, 20, 36, 48};

        int target = 36;

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                break;
            }

            else if (arr[mid] < target) {
                start = mid + 1;
            }

            else {
                end = mid - 1;
            }
        }
    }
}