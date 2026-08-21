#multiplication table

import java.util.Scanner;

public class MultiplicationTable
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to print its multiplication table: ");
        int no = scanner.nextInt();

        System.out.println("\nMultiplication Table of " + no + ":");

        for (int i = 1; i <= 10; i++)
        {
            int result = no * i;
            System.out.println(no + " x " + i + " = " + result);
        }

        scanner.close();
    }
}

