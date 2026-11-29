package org.sombriks.idealize.buildscripts;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

public class GradleBuild implements BuildScript {

    private final Path originalPath;

    public GradleBuild(Path originalPath) {
        this.originalPath = originalPath;
    }

    @Override
    public BuildScript process() throws IOException {
        return this;
    }

    @Override
    public Path getOriginalPath() {
        return originalPath;
    }


    @Override
    public Path getSourcesPath() {
        // an educated guess
        return getOriginalPath().getParent().resolve("src", "main", "java");
    }

    @Override
    public Path getResourcesPath() {
        // an educated guess
        return getOriginalPath().getParent().resolve("src", "main", "resources");
    }

    @Override
    public Path getTestSourcesPath() {
        // an educated guess
        return getOriginalPath().getParent().resolve("src", "test", "java");
    }

    @Override
    public Path getTestResourcesPath() {
        // an educated guess
        return getOriginalPath().getParent().resolve("src", "test", "resources");
    }

    @Override
    public String getProjectName() {
        return "";
    }

    @Override
    public String getGroupId() {
        return "";
    }

    @Override
    public String getArtifactId() {
        return "";
    }

    @Override
    public String getVersion() {
        return "";
    }

    @Override
    public JvmDetails getJvmDetails() {
        return null;
    }

    @Override
    public Map<String, Set<Dependency>> getLibraries() {
        return Map.of();
    }
}
