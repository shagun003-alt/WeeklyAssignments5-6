import java.util.Scanner;

public class Reverse {
    //import java.util.Scanner;


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int number = sc.nextInt();
            int temp = number;
            int count = 0;

            while (temp != 0) {
                count++;
                temp /= 10;
            }

            int[] digits = new int[count];
            temp = number;
            int index = 0;

            while (temp != 0) {
                digits[index] = temp % 10;
                temp /= 10;
                index++;
            }

            int[] reverse = new int[count];

            for (int i = 0; i < count; i++) {
                reverse[i] = digits[count - 1 - i];
            }

            for (int i = 0; i < count; i++) {
                System.out.print(reverse[i]);
            }

            sc.close();
        }
    }

