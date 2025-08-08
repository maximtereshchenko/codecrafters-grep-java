package io.codecrafters;

import java.util.Scanner;

final class Main {

    public static void main(String[] args) {
        System.exit(exitCode(regularExpression(args[1]), input()));
    }

    private static RegularExpression regularExpression(String regularExpression) {
        return new RegularExpressionFactory().regularExpression(regularExpression);
    }

    private static int exitCode(RegularExpression regularExpression, String input) {
        for (var i = 0; i < input.length(); i++) {
            if (regularExpression.matches(input.charAt(i))) {
                return 0;
            }
        }
        return 1;
    }

    private static String input() {
        return new Scanner(System.in).nextLine();
    }
}
