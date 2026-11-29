package org.sombriks.idealize.buildscripts;

import java.nio.file.Path;

public interface BuildScript {

    static BuildScript fromPath(Path path) {
        if(path.endsWith("pom.xml")) return new MavenPom(path);
        throw new IllegalArgumentException("The provided build script is not supported");
    }
}
