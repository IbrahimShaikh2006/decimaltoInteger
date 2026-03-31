public class decimalToBinarypart(c) {
    import java.util.Scanner;



    // User-defined function
    public static String toBinaryString(int number) {
        // Special case for 0
        if (number == 0) {
            return "0";
        }

        String binary = "";

        while (number > 0) {
            int remainder = number % 2;
            binary = remainder + binary; // prepend digit
            number = number / 2;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        String result = toBinaryString(num);

        System.out.println("Binary representation: " + result);
    }

}
