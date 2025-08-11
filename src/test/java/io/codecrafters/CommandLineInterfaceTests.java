package io.codecrafters;

import io.codecrafters.cli.Arguments;
import io.codecrafters.cli.CommandLineInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

final class CommandLineInterfaceTests {

    @Test
    void givenStandardIn_whenMatched_thenExitCode0() throws IOException {
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            new StringReader("match"),
            outputStream,
            "-E",
            "regular expression"
        );

        assertThat(commandLineInterface.exitCode()).isZero();
        assertThat(outputStream).hasToString("");
    }

    @Test
    void givenStandardIn_whenNotMatched_thenExitCode1() throws IOException {
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            new StringReader("not match"),
            outputStream,
            "-E",
            "regular expression"
        );

        assertThat(commandLineInterface.exitCode()).isOne();
        assertThat(outputStream).hasToString("");
    }

    @Test
    void givenSingleFile_whenMatched_thenMatchingLinePrinted(@TempDir Path path)
        throws IOException {
        var file = Files.write(path.resolve("file"), List.of("match", "not match"));
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            Reader.nullReader(),
            outputStream,
            "-E",
            "regular expression",
            file.toString()
        );

        assertThat(commandLineInterface.exitCode()).isZero();
        assertThat(outputStream.toString(StandardCharsets.UTF_8))
            .isEqualToIgnoringNewLines("match");
    }

    @Test
    void givenSingleFile_whenMatchedMultipleLines_thenMatchingLinesPrinted(@TempDir Path path)
        throws IOException {
        var file = Files.write(path.resolve("file"), List.of("match", "not match", "match"));
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            Reader.nullReader(),
            outputStream,
            "-E",
            "regular expression",
            file.toString()
        );

        assertThat(commandLineInterface.exitCode()).isZero();
        assertThat(outputStream.toString(StandardCharsets.UTF_8))
            .isEqualToIgnoringNewLines("""
                                       match
                                       match
                                       """);
    }

    @Test
    void givenMultipleFiles_whenMatched_thenMatchingLineInEachFilePrinted(@TempDir Path path)
        throws IOException {
        var first = Files.write(path.resolve("first"), List.of("match", "not match"));
        var second = Files.write(path.resolve("second"), List.of("not match", "match"));
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            Reader.nullReader(),
            outputStream,
            "-E",
            "regular expression",
            first.toString(),
            second.toString()
        );

        assertThat(commandLineInterface.exitCode()).isZero();
        assertThat(outputStream.toString(StandardCharsets.UTF_8))
            .isEqualToIgnoringNewLines(
                """
                %s:match
                %s:match
                """
                    .formatted(first, second)
            );
    }

    @Test
    void givenDirectory_whenMatched_thenMatchingLineInEachFilePrinted(@TempDir Path path)
        throws IOException {
        var first = Files.write(path.resolve("first"), List.of("match", "not match"));
        var second = Files.write(path.resolve("second"), List.of("not match", "match"));
        var outputStream = new ByteArrayOutputStream();
        var commandLineInterface = commandLineInterface(
            Reader.nullReader(),
            outputStream,
            "-E",
            "regular expression",
            "-r",
            path.toString()
        );

        assertThat(commandLineInterface.exitCode()).isZero();
        assertThat(outputStream.toString(StandardCharsets.UTF_8))
            .isEqualToIgnoringNewLines(
                """
                %s:match
                %s:match
                """
                    .formatted(first, second)
            );
    }

    private CommandLineInterface commandLineInterface(
        Reader reader,
        OutputStream outputStream,
        String... args
    ) throws IOException {
        return Arguments.from(args)
                   .commandLineInterface(
                       new FakeCompiler(),
                       new BufferedReader(reader),
                       new PrintStream(outputStream)
                   );
    }
}
