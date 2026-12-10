/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.Calendar;
import java.util.Scanner;

/**
 *
 * @author apple
 */
public class Validation {

    private static final Scanner sc = new Scanner(System.in);

    private static final String PHONE = "^0\\d{9,}$";
    private static final String EMAIL = "^[A-Za-z\\d._%+-]+@[A-Za-z\\d.-]+\\.[A-Za-z]{2,}$";

    public static String inputString(String notify) {
        while (true) {
            System.out.println(notify);
            String result = sc.nextLine().trim();
            if (!result.isEmpty()) {
                return result;
            }
            System.out.println("Input cannot be empty!");
        }
    }

    public static int inputInt(String notify, int min, int max) {
        while (true) {
            try {
                System.out.println(notify);
                int result = Integer.parseInt(sc.nextLine().trim());
                if (result >= min && result <= max) {
                    return result;
                }
                System.out.print("Please input in a range [" + min + " to " + max + "]! ");
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer format!");
            }
        }
    }

    public static String inputDate(String message) {
        while (true) {
            String input = inputString(message);

            if (!input.matches("\\d{4,}")) {
                System.out.println("Please input valid year (yyyy): ");
                continue;
            }

            int year = Integer.parseInt(input);
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);

            if (year < 1900 || year > currentYear) {
                System.out.println("Need input a year less than or equal to current year");
                continue;
            }

            return input;
        }
    }

    public static String inputPhone(String message) {
        while (true) {
            String input = inputString(message);

            if (input.matches(PHONE)) {
                return input;
            }
            System.out.println("Input must true fomart! eg: 0123456789");
        }
    }

    public static String inputEmail(String message) {
        while (true) {
            String input = inputString(message);

            if (input.matches(EMAIL)) {
                return input;
            }
            System.out.println("Input must true fomart! eg: aaaa@edu.fpt.com");
        }
    }

    public static int inputYearExperience(String message) {
        while (true) {
            System.out.println(message);
            try {
                int input = Integer.parseInt(sc.nextLine());

                if (input >= 0 && input <= 100) {
                    return input;
                }
                System.out.println("Input must be range of 0 to 100");
            } catch (NumberFormatException e) {
                System.out.println("Please input integer number!");
            }
        }
    }

    public static String inputRankOfGraduation(String message) {
        while (true) {
            String input = inputString(message);

            if (input.equalsIgnoreCase("excellence")
                    || input.equalsIgnoreCase("good")
                    || input.equalsIgnoreCase("fair")
                    || input.equalsIgnoreCase("poor")) {
                return input;
            }
            System.out.println("Input nmust be (Excellence, Good, Fair, Poor)");
        }
    }

    public static boolean inputYN(String message) {
        while (true) {
            String input = inputString(message);

            if (input.equalsIgnoreCase("y")) {
                return true;
            }
            if (input.equalsIgnoreCase("n")) {
                return false;
            }
        }
    }

}
