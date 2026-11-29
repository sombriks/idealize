package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;

public class JbangRoot implements BuildScript {

    private final Path path;

    public JbangRoot(Path path) {
        this.path = path;
    }

    @Override
    public BuildScript execute() {
        return null;
    }
}
