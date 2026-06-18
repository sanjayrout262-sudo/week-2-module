package questions;


    import java.util.Scanner;

    public class priotizebug {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int N = sc.nextInt();
            int[] priorities = new int[N];

            for (int i = 0; i < N; i++) {
                priorities[i] = sc.nextInt();
            }

            for (int i = 0; i < N - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < N; j++) {
                    if (priorities[j] < priorities[minIndex]) {
                        minIndex = j;
                    }
                }
                int temp = priorities[minIndex];
                priorities[minIndex] = priorities[i];
                priorities[i] = temp;
            }

            for (int p : priorities) {
                System.out.print(p + " ");
            }

            sc.close();
        }
    }


