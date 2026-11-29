package org.sombriks.idealize.actions;

import java.nio.file.Path;

public class DigestScript {

    private final Path buildScript;
    private final boolean force;

    public DigestScript(Path buildScript, boolean force) {
        this.buildScript = buildScript;
        this.force = force;
    }

    public int execute() {
        System.out.println("Executing digest script %s %s".formatted(buildScript, force));
        return 1;
    }
}
