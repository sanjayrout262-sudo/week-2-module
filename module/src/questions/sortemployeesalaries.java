package questions;


    import java.util.Scanner;

    public class sortemployeesalaries {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = Integer.parseInt(sc.nextLine().trim());

            String[] parts = sc.nextLine().trim().split("\\s+");
            long[] salaries = new long[n];

            for (int i = 0; i < n; i++) {
                salaries[i] = Long.parseLong(parts[i]);
            }

            bubbleSort(salaries);

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append(salaries[i]);
                if (i != n - 1) sb.append(" ");
            }
            System.out.println(sb.toString());

            sc.close();
        }

        static void bubbleSort(long[] arr) {
            int n = arr.length;

            for (int i = 0; i < n - 1; i++) {
                boolean swapped = false;

                for (int j = 0; j < n - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        long temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                        swapped = true;
                    }
                }

                if (!swapped) break;
            }
        }
    }

