package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;

public final class CommandLineInterface {

    private final RegularExpression regularExpression;
    private final BufferedReader standardInput;
    private final PrintStream printStream;
    private final List<Source> sources;

    CommandLineInterface(
        RegularExpression regularExpression,
        BufferedReader standardInput,
        PrintStream printStream,
        List<Source> sources
    ) {
        this.regularExpression = regularExpression;
        this.standardInput = standardInput;
        this.printStream = printStream;
        this.sources = sources;
    }

    public int exitCode() throws IOException {
        var exitCode = 1;
        for (var source : sources) {
            var matches = source.matches(regularExpression, standardInput);
            if (!matches.isEmpty()) {
                exitCode = 0;
            }
            matches.forEach(match -> match.accept(printStream));
        }
        return exitCode;
    }
}
