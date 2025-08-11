package io.codecrafters;

import io.codecrafters.core.RegularExpression;
import io.codecrafters.core.RegularExpressionFactory;

import java.util.Scanner;

final class Main {

    public static void main(String[] args) {
        System.exit(exitCode(regularExpression(args[1]), input()));
    }

    private static RegularExpression regularExpression(String regularExpression) {
        return new RegularExpressionFactory().regularExpression(regularExpression);
    }

    private static int exitCode(RegularExpression regularExpression, String input) {
        if (regularExpression.match(input).isEmpty()) {
            return 1;
        }
        return 0;
    }

    private static String input() {
        return new Scanner(System.in).nextLine();
    }
}
