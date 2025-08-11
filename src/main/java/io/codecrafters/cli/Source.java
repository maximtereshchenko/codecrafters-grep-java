package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

abstract class Source {

    final List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader reader,
        BiConsumer<PrintStream, String> lineConsumer
    ) throws IOException {
        var matches = new ArrayList<Consumer<PrintStream>>();
        for (var line = reader.readLine(); line != null; line = reader.readLine()) {
            if (regularExpression.match(line).isPresent()) {
                var finalLine = line;
                matches.add(printStream -> lineConsumer.accept(printStream, finalLine));
            }
        }
        return matches;
    }

    abstract List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader standardInput
    ) throws IOException;
}
