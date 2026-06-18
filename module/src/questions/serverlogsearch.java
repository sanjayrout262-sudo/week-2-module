package questions;


    import java.util.Scanner;

    public class serverlogsearch {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int N = sc.nextInt();
            int[] logs = new int[N];

            for (int i = 0; i < N; i++) {
                logs[i] = sc.nextInt();
            }

            int target = sc.nextInt();

            boolean found = binarySearch(logs, target);

            if (found) {
                System.out.println("Log Found");
            } else {
                System.out.println("Log Not Found");
            }

            sc.close();
        }

        public static boolean binarySearch(int[] arr, int target) {
            int left = 0, right = arr.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (arr[mid] == target) {
                    return true; // Found
                } else if (arr[mid] < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return false;
        }
    }


