package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.function.Consumer;

final class StandardInputSource extends Source {

    @Override
    List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader standardInput
    ) throws IOException {
        return matches(regularExpression, standardInput, (printStream, line) -> {});
    }
}
