package io.codecrafters.cli;

import io.codecrafters.core.RegularExpressionCompiler;

import java.io.BufferedReader;
import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public final class Arguments {

    private final String regularExpression;
    private final List<Path> paths;

    private Arguments(String regularExpression, List<Path> paths) {
        this.regularExpression = regularExpression;
        this.paths = paths;
    }

    public static Arguments from(String[] args) {
        var regularExpression = "";
        var paths = new ArrayList<Path>();
        for (var i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-E" -> regularExpression = args[++i];
                default -> paths.add(Paths.get(args[i]));
            }
        }
        return new Arguments(regularExpression, paths);
    }

    public CommandLineInterface commandLineInterface(
        RegularExpressionCompiler compiler,
        BufferedReader standardInput,
        PrintStream printStream
    ) {
        return new CommandLineInterface(
            compiler.regularExpression(regularExpression),
            standardInput,
            printStream,
            sources()
        );
    }

    private List<Source> sources() {
        if (paths.isEmpty()) {
            return List.of(new StandardInputSource());
        }
        if (paths.size() == 1) {
            return List.of(new FileSource(paths.getFirst(), path -> ""));
        }
        return paths.stream()
                   .<Source>map(path -> new FileSource(path, "%s:"::formatted))
                   .toList();
    }
}
