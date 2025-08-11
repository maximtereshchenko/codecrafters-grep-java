package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;
import io.codecrafters.core.RegularExpressionCompiler;

import java.io.BufferedReader;
import java.util.stream.Collectors;

public final class CommandLineInterface {

    private final RegularExpression regularExpression;
    private final BufferedReader reader;

    private CommandLineInterface(
        RegularExpression regularExpression,
        BufferedReader reader
    ) {
        this.regularExpression = regularExpression;
        this.reader = reader;
    }

    public static CommandLineInterface from(
        RegularExpressionCompiler compiler,
        BufferedReader reader,
        String[] args
    ) {
        var arguments = Arguments.from(args);
        return new CommandLineInterface(
            compiler.regularExpression(arguments.regularExpression()),
            reader
        );
    }

    public int exitCode() {
        return regularExpression.match(
                reader.lines()
                    .collect(Collectors.joining(System.lineSeparator()))
            )
                   .map(match -> 0)
                   .orElse(1);
    }

    private record Arguments(String regularExpression) {

        static Arguments from(String[] args) {
            var regularExpression = "";
            for (var i = 0; i < args.length; i++) {
                switch (args[i]) {
                    case "-E" -> regularExpression = args[++i];
                    default -> throw new IllegalArgumentException(args[i]);
                }
            }
            return new Arguments(regularExpression);
        }
    }
}
