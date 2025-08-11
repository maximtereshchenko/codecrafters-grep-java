package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

final class MultipleFilesSource implements Source {

    private final List<Path> paths;

    MultipleFilesSource(List<Path> paths) {
        this.paths = paths;
    }

    @Override
    public List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader standardInput
    ) throws IOException {
        var matches = new ArrayList<Consumer<PrintStream>>();
        for (var path : paths) {
            try (var reader = Files.newBufferedReader(path)) {
                for (var line = reader.readLine(); line != null; line = reader.readLine()) {
                    if (regularExpression.match(line).isPresent()) {
                        var finalLine = line;
                        matches.add(printStream -> printStream.printf("%s:%s%n", path, finalLine));
                    }
                }
            }
        }
        return matches;
    }
}
