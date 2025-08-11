package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

final class StandardInputSource implements Source {

    @Override
    public List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader standardInput
    ) throws IOException {
        var matches = new ArrayList<Consumer<PrintStream>>();
        for (var line = standardInput.readLine(); line != null; line = standardInput.readLine()) {
            if (regularExpression.match(line).isPresent()) {
                matches.add(printStream -> {});
            }
        }
        return matches;
    }
}
