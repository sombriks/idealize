package org.sombriks.idealize.buildscripts;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class JbangRoot implements BuildScript {

    private final Path originalPath;

    private String projectMame;
    private JvmDetails jvmDetails;
    private Map<String, Set<Dependency>> libraries = new HashMap<>();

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
        projectMame = info.getString("mainClass");
        jvmDetails = new JvmDetails(){
            @Override
            public String getJavaVersion() {
                return info.getString("javaVersion");
            }

            @Override
            public String getJavaHome() {
                return info.getString("availableJdkPath");
            }
        };
        Set<Dependency> resolvedDependencies = info
                .getJSONArray("resolvedDependencies")
                .toList()
                .stream()
                .map(Object::toString)
                .map(s -> (Dependency) new Dependency() {
                    @Override
                    public String getName() {
                        return s;
                    }

                    @Override
                    public String getPath() {
                        return s;
                    }
                })
                .collect(Collectors.toSet());
        libraries.put("resolvedDependencies", resolvedDependencies);
        // TODO parse maven coordinates
        //  and do a better job on source folder detection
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
        return projectMame;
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
        return jvmDetails;
    }

    @Override
    public Map<String, Set<Dependency>> getLibraries() {
        return libraries;
    }
}
