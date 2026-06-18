package questions;


    import java.util.Scanner;

    public class sortwebsite {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int N = sc.nextInt();
            int[] times = new int[N];

            for (int i = 0; i < N; i++) {
                times[i] = sc.nextInt();
            }

            for (int i = 1; i < N; i++) {
                int key = times[i];
                int j = i - 1;

                while (j >= 0 && times[j] > key) {
                    times[j + 1] = times[j];
                    j--;
                }
                times[j + 1] = key;
            }

            for (int t : times) {
                System.out.print(t + " ");
            }

            sc.close();
        }
    }


