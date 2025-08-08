package io.codecrafters;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.util.Scanner;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        var parser = new RegularExpressionParserParser(
            new CommonTokenStream(
                new RegularExpressionParserLexer(
                    CharStreams.fromString(args[1])
                )
            )
        );
        var listener = new RegularExpressionListener();
        new ParseTreeWalker().walk(listener, parser.regularExpression());
        System.exit(listener.predicate().test((input())) ? 0 : 1);
    }

    private static String input() {
        return new Scanner(System.in).nextLine();
    }

    private static final class RegularExpressionListener
        extends RegularExpressionParserBaseListener {

        private Predicate<String> predicate;

        @Override
        public void enterCharacter(RegularExpressionParserParser.CharacterContext ctx) {
            predicate = input -> input.contains(ctx.getText());
        }

        @Override
        public void enterAnyDigit(RegularExpressionParserParser.AnyDigitContext ctx) {
            predicate = input -> {
                for (var i = 0; i < input.length(); i++) {
                    if (Character.isDigit(input.charAt(i))) {
                        return true;
                    }
                }
                return false;
            };
        }

        Predicate<String> predicate() {
            return predicate;
        }
    }
}
