public class decimaltoBinaryPart(b) {
    import java.util.Scanner;


    // User-defined function
    public static int[] toBinaryArray(int number) {
        // Special case for 0
        if (number == 0) {
            return new int[]{0};
        }

        int temp = number;
        int count = 0;

        // Count number of binary digits
        while (temp > 0) {
            temp = temp / 2;
            count++;
        }

        int[] binaryArray = new int[count];

        // Fill array with binary digits (in reverse order)
        int index = count - 1;
        while (number > 0) {
            binaryArray[index] = number % 2;
            number = number / 2;
            index--;
        }

        return binaryArray;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        int[] result = toBinaryArray(num);

        System.out.print("Binary representation: ");
        for (int digit : result) {
            System.out.print(digit);
        }
    }
}
