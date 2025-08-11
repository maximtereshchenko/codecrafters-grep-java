package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

final class FileSource extends Source {

    private final Path path;
    private final Function<Path, String> function;

    FileSource(Path path, Function<Path, String> function) {
        this.path = path;
        this.function = function;
    }

    @Override
    List<Consumer<PrintStream>> matches(
        RegularExpression regularExpression,
        BufferedReader standardInput
    ) throws IOException {
        try (var reader = Files.newBufferedReader(path)) {
            return matches(
                regularExpression,
                reader,
                (printStream, line) -> printStream.printf("%s%s%n", function.apply(path), line)
            );
        }
    }
}
