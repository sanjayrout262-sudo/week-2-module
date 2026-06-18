package questions;

import java.util.Scanner;

    public class fraudtrns {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input
            int N = sc.nextInt();
            int[] transactions = new int[N];

            for (int i = 0; i < N; i++) {
                transactions[i] = sc.nextInt();
            }

            int suspiciousId = sc.nextInt();

            // Linear Search
            boolean found = false;
            for (int i = 0; i < N; i++) {
                if (transactions[i] == suspiciousId) {
                    System.out.println("Fraud Transaction Found");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Transaction Not Found");
            }

            sc.close();
        }
    }


