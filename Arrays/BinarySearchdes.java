public class BinarySearchdes {
    public static void main(String args[]) {

        int arr[] = {90, 76, 45, 34, 21, 14, 1};
        int target = 21;

        int start = 0;
        int end = arr.length - 1;
        boolean found = false;

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                System.out.println("Index: " + mid);
                found = true;
                break;
            }
            else if (arr[mid] > target) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        if (found == false) {
            System.out.println("Element not found");
        }
    }
}