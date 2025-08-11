package io.codecrafters.cli;

import java.io.BufferedReader;
import java.io.IOException;

@FunctionalInterface
interface BufferedReaderSupplier {

    BufferedReader reader() throws IOException;
}
