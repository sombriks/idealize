package org.sombriks.idealize.buildscripts;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

public class GradleBuild extends BuildScript.MavenLaytout {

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
