package io.codecrafters.cli;

import io.codecrafters.core.RegularExpression;
import io.codecrafters.core.RegularExpressionCompiler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Consumer;

public final class CommandLineInterface {

    private final RegularExpression regularExpression;
    private final BufferedReaderSupplier readerSupplier;
    private final Consumer<String> lineConsumer;

    private CommandLineInterface(
        RegularExpression regularExpression,
        BufferedReaderSupplier readerSupplier,
        Consumer<String> lineConsumer
    ) {
        this.regularExpression = regularExpression;
        this.readerSupplier = readerSupplier;
        this.lineConsumer = lineConsumer;
    }

    public static CommandLineInterface from(
        RegularExpressionCompiler compiler,
        BufferedReader standardInputReader,
        PrintStream printStream,
        String[] args
    ) {
        var arguments = Arguments.from(args);
        return new CommandLineInterface(
            compiler.regularExpression(arguments.regularExpression()),
            bufferedReaderSupplier(arguments, standardInputReader),
            lineConsumer(arguments, printStream)
        );
    }

    private static BufferedReaderSupplier bufferedReaderSupplier(
        Arguments arguments,
        BufferedReader standardInputReader
    ) {
        if (arguments.path() == null) {
            return () -> standardInputReader;
        }
        return () -> Files.newBufferedReader(arguments.path());
    }

    private static Consumer<String> lineConsumer(Arguments arguments, PrintStream printStream) {
        if (arguments.path() == null) {
            return line -> {};
        }
        return printStream::println;
    }

    public int exitCode() throws IOException {
        try (var reader = readerSupplier.reader()) {
            var exitCode = 1;
            for (var line = reader.readLine(); line != null; line = reader.readLine()) {
                if (regularExpression.match(line).isPresent()) {
                    lineConsumer.accept(line);
                    exitCode = 0;
                }
            }
            return exitCode;
        }
    }

    @FunctionalInterface
    private interface BufferedReaderSupplier {

        BufferedReader reader() throws IOException;
    }

    private record Arguments(String regularExpression, Path path) {

        static Arguments from(String[] args) {
            var regularExpression = "";
            Path path = null;
            for (var i = 0; i < args.length; i++) {
                switch (args[i]) {
                    case "-E" -> regularExpression = args[++i];
                    default -> path = Paths.get(args[i]);
                }
            }
            return new Arguments(regularExpression, path);
        }
    }
}
