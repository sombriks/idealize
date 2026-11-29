package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;

public class MavenPom implements BuildScript {

    private final Path path;

    public MavenPom(Path path) {
        this.path = path;
    }

    @Override
    public BuildScript execute() {
        return null;
    }
}
