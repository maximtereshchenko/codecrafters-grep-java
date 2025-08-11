package io.codecrafters;

import io.codecrafters.cli.Arguments;
import io.codecrafters.core.AntlrCompiler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

final class Main {

    public static void main(String[] args) throws IOException {
        System.exit(
            Arguments.from(args)
                .commandLineInterface(
                    new AntlrCompiler(),
                    new BufferedReader(new InputStreamReader(System.in)),
                    System.out
                )
                .exitCode()
        );
    }
}
