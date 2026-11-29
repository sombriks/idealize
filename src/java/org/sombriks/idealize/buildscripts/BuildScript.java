package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

public interface BuildScript {

    static BuildScript fromPath(Path originalPath) {
        if (originalPath.endsWith("pom.xml")) return new MavenPom(originalPath);
        if (originalPath.endsWith("build.gradle")) return new GradleBuild(originalPath);
        if (originalPath.toString().endsWith(".java")) return new JbangRoot(originalPath);
        throw new IllegalArgumentException("Unable to resolve the build script");
    }

    BuildScript process();

    //@formatter:off
    Path getOriginalPath();
    Path getSourcesPath();
    Path getResourcesPath();
    Path getTestSourcesPath();
    Path getTestResourcesPath();
    String getProjectName();
    String getGroupId();
    String getArtifactId();
    String getVersion();
    JvmDetails getJvmDetails();
    Map<String, Set<Dependency>> getLibraries();
    //@formatter:on

    interface JvmDetails {
    }

    interface Dependency {
    }
}
