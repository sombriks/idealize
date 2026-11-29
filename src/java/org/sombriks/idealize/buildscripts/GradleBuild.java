package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;

public class GradleBuild implements BuildScript {

    private final Path path;

    public GradleBuild(Path path) {
        this.path = path;
    }

    @Override
    public BuildScript execute() {
        return null;
    }
}
