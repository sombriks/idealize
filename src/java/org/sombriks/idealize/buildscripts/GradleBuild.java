package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

public class GradleBuild implements BuildScript {

    private final Path originalPath;

    public GradleBuild(Path originalPath) {
        this.originalPath = originalPath;
    }

    @Override
    public BuildScript process() {
        return this;
    }

    @Override
    public Path getOriginalPath() {
        return originalPath;
    }

    @Override
    public Path getSourcesPath() {
        return null;
    }

    @Override
    public Path getResourcesPath() {
        return null;
    }

    @Override
    public Path getTestSourcesPath() {
        return null;
    }

    @Override
    public Path getTestResourcesPath() {
        return null;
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
