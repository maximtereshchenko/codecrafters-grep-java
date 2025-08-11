package io.codecrafters;

import io.codecrafters.cli.CommandLineInterface;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringReader;

import static org.assertj.core.api.Assertions.assertThat;

final class CommandLineInterfaceTests {

    @Test
    void givenStandardIn_whenMatched_thenExitCode0() {
        var commandLineInterface = commandLineInterface(
            new StringReader("match"),
            "-E",
            "regular expression"
        );

        assertThat(commandLineInterface.exitCode()).isZero();
    }

    @Test
    void givenStandardIn_whenNotMatched_thenExitCode1() {
        var commandLineInterface = commandLineInterface(
            new StringReader("not match"),
            "-E",
            "regular expression"
        );

        assertThat(commandLineInterface.exitCode()).isOdd();
    }

    private CommandLineInterface commandLineInterface(
        Reader reader,
        String... args
    ) {
        return CommandLineInterface.from(
            new FakeCompiler(),
            new BufferedReader(reader),
            args
        );
    }
}
