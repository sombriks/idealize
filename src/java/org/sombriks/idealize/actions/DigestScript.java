package org.sombriks.idealize.actions;

import org.sombriks.idealize.buildscripts.BuildScript;
import org.sombriks.idealize.outputs.LibraryXML;
import org.sombriks.idealize.outputs.MiscXML;
import org.sombriks.idealize.outputs.ModuleXML;
import org.sombriks.idealize.outputs.ProjectIML;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DigestScript {

    private static final String SUPPORTED_SCRIPTS = "(pom\\.xml|build\\.gradle|.+\\.java)";

    private final Path buildScript;
    private final boolean force;
    private final Path projectRoot;

    public DigestScript(Path buildScript, boolean force, Path projectRoot) {
        this.buildScript = buildScript;
        this.force = force;
        this.projectRoot = projectRoot;
    }

    public int execute() throws IOException {
        if (buildScript == null)
            throw new IllegalArgumentException("Build script path cannot be null");
        if (!Files.exists(buildScript))
            throw new IllegalArgumentException("Build script path does not exists");
        if (Files.isDirectory(buildScript))
            throw new IllegalArgumentException("Build script path can not be a directory");
        if (Files.size(buildScript) == 0)
            throw new IllegalArgumentException("Build script cannot be empty");
        if (!buildScript.getFileName().toString().matches(SUPPORTED_SCRIPTS))
            throw new IllegalArgumentException("The provided build script is not supported");

        Path root = projectRoot == null
                ? Path.of("").toAbsolutePath().normalize()
                : projectRoot.toAbsolutePath().normalize();
        if (!Files.exists(root) || !Files.isDirectory(root))
            throw new IllegalArgumentException("Project root must be an existing directory");

        Path dotIDEA = root.resolve(".idea");
        if (Files.exists(dotIDEA) && !force)
            throw new IllegalArgumentException("The `.idea` directory already exists. use --force to generate anyway.");

        try {
            System.out.println("Generating `.idea` directory at [%s] from [%s]".formatted(root, buildScript));
            BuildScript build = BuildScript.fromPath(buildScript).process();

            ProjectIML iml = new ProjectIML(build);
            ModuleXML module = new ModuleXML(build);
            MiscXML misc = new MiscXML(build);
            LibraryXML library = new LibraryXML(build);

            iml.output(dotIDEA, force);
            module.output(dotIDEA, force);
            misc.output(dotIDEA, force);
            library.output(dotIDEA, force);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Generated [%s], go check the result!".formatted(dotIDEA));
        return 0;
    }
}
