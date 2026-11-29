package org.sombriks.idealize;

import org.sombriks.idealize.actions.DigestScript;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.Callable;

@Command(
        name = "idealize",
        description = "Generate IntelliJ project files from an existing build script.",
        version = "0.0.1-SNAPSHOT",
        mixinStandardHelpOptions = true
)
public class Assimilator implements Callable<Integer> {

    @Option(names = {"-f", "--force"}, description = "Overwrite existing IDEA files, beware!")
    private boolean force;

    @Option(names = {"-pr", "--project-root"}, paramLabel = "DIRECTORY",
            description = "Project root where generated files will be placed. Defaults to the current working directory.")
    private Path projectRoot;

    @Parameters(index = "0", arity = "1", paramLabel = "BUILD-SCRIPT",
            description = "Build script to assimilate")
    private Path buildScript;

    @Override
    public Integer call() throws IOException {
        return new DigestScript(buildScript, force, projectRoot).execute();
    }

    public static int execute(String... args) {
        CommandLine cmd = new CommandLine(new Assimilator());
        cmd.setExecutionExceptionHandler((ex, commandLine, parseResult) -> {
            System.err.println("Import failed:[%s]".formatted(ex.getMessage()));
            return 1;
        });
        return cmd.execute(args);
    }

    public static void main(String... args) {
        System.exit(execute(args));
    }
}
