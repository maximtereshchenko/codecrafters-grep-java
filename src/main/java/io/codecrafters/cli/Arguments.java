package io.codecrafters.cli;

import io.codecrafters.core.RegularExpressionCompiler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public final class Arguments {

    private final String regularExpression;
    private final boolean recursive;
    private final List<Path> paths;

    private Arguments(String regularExpression, boolean recursive, List<Path> paths) {
        this.regularExpression = regularExpression;
        this.recursive = recursive;
        this.paths = paths;
    }

    public static Arguments from(String[] args) {
        var regularExpression = "";
        var recursive = false;
        var paths = new ArrayList<Path>();
        for (var i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-E" -> regularExpression = args[++i];
                case "-r" -> recursive = true;
                default -> paths.add(Paths.get(args[i]));
            }
        }
        return new Arguments(regularExpression, recursive, paths);
    }

    public CommandLineInterface commandLineInterface(
        RegularExpressionCompiler compiler,
        BufferedReader standardInput,
        PrintStream printStream
    ) throws IOException {
        return new CommandLineInterface(
            compiler.regularExpression(regularExpression),
            standardInput,
            printStream,
            sources()
        );
    }

    private List<Source> sources() throws IOException {
        if (paths.isEmpty()) {
            return List.of(new StandardInputSource());
        }
        var resolved = resolvedPaths();
        if (resolved.size() == 1) {
            return List.of(new FileSource(resolved.getFirst(), path -> ""));
        }
        return resolved.stream()
                   .<Source>map(path -> new FileSource(path, "%s:"::formatted))
                   .toList();
    }

    private List<Path> resolvedPaths() throws IOException {
        if (!recursive) {
            return paths;
        }
        var resolved = new ArrayList<Path>();
        for (var path : paths) {
            try (var stream = Files.walk(path)) {
                stream.filter(Files::isRegularFile).forEach(resolved::add);
            }
        }
        return resolved;
    }
}
