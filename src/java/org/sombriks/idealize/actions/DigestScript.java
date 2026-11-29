package org.sombriks.idealize.actions;

import java.nio.file.Files;
import java.nio.file.Path;

public class DigestScript {

    private final Path buildScript;
    private final boolean force;

    public DigestScript(Path buildScript, boolean force) {
        this.buildScript = buildScript;
        this.force = force;
    }

    public int execute() {
        if (buildScript == null)
            throw new RuntimeException("Build script path cannot be null");
        if (!Files.exists(buildScript))
            throw new RuntimeException("Build script path does not exists");
        if (Files.isDirectory(buildScript))
            throw new RuntimeException("Build script path can not be a directory");
        return 0;
    }
}
