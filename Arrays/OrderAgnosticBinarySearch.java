public class OrderAgnosticBinarySearch {
    public static void main(String args[]) {

        int arr[] = {90, 76, 45, 34, 21, 14, 1};
        int target = 1;

        int start = 0;
        int end = arr.length - 1;

        // Identify sorting order
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                System.out.println("Index: " + mid);
                break;
            }

            if (isAsc) {

                if (arr[mid] < target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }

            } else {

                if (arr[mid] > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
    }
}