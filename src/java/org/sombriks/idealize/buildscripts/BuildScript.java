package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;

public interface BuildScript {

    static BuildScript fromPath(Path path) {
        if(path.endsWith("pom.xml")) return new MavenPom(path);
        if(path.endsWith("build.gradle")) return new GradleBuild(path);
        if(path.toString().endsWith(".java")) return new JbangRoot(path);
        throw new IllegalArgumentException("Unable to resolve the build script");
    }

    BuildScript execute();
}
