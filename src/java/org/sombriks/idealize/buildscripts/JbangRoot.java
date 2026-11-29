package org.sombriks.idealize.buildscripts;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class JbangRoot implements BuildScript {

    private final Path originalPath;

    private String projectMame;

    public JbangRoot(Path originalPath) {
        this.originalPath = originalPath;
    }

    @Override
    public BuildScript process() throws IOException, InterruptedException {
        Process proc = new ProcessBuilder("jbang", "info", "tools", originalPath.toString()).start();
        String data = proc.inputReader().lines().collect(Collectors.joining(System.lineSeparator()));
        int exitCode = proc.waitFor();
        if (exitCode != 0)
            throw new RuntimeException("jbang info tools failed with exit code " + exitCode);
        org.json.JSONObject info = new org.json.JSONObject(data);
        List<String> resolvedDependencies = info
                .getJSONArray("resolvedDependencies")
                .toList()
                .stream()
                .map(Object::toString)
                .toList();
        projectMame = info.getString("mainClass");
        String javaVersion = info.getString("javaVersion");
        String javaHome = info.getString("availableJdkPath");
        return this;
    }

    @Override
    public Path getOriginalPath() {
        return originalPath;
    }

    @Override
    public Path getSourcesPath() {
        // that might be very wrong
        return getOriginalPath();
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
        return this.projectMame;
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
