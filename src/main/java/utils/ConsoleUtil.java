package utils;

import java.util.Scanner;

public class ConsoleUtil {

    public static String getInput(String message) {
        Scanner sc = new Scanner(System.in);
        System.out.print(message + " : ");
        return sc.nextLine();
    }
}
