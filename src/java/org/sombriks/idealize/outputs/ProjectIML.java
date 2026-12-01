package org.sombriks.idealize.outputs;

import org.sombriks.idealize.buildscripts.BuildScript;

import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.ClasspathLoader;
import io.pebbletemplates.pebble.template.PebbleTemplate;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ProjectIML implements OutputConfig {

    private static final String TEMPLATE = "org/sombriks/idealize/outputs/project.iml.peb";
    private final BuildScript build;

    public ProjectIML(BuildScript build) {
        this.build = build;
    }

    @Override
    public void output(Path dotIDEA, boolean force) throws IOException {
        String projectName = build.getProjectName();
        if (projectName == null || projectName.isBlank()) {
            projectName = "project";
        }
        Path outputFile = dotIDEA.resolve(projectName + ".iml");
        if (!force && Files.exists(outputFile)) {
            throw new IllegalArgumentException("File [%s] already exists".formatted(outputFile));
        }
        if (!Files.exists(dotIDEA)) {
            Files.createDirectories(dotIDEA);
        }
        if (!Files.exists(outputFile)) {
            Files.createFile(outputFile);
        }

        Path absoluteDotIDEA = dotIDEA.toAbsolutePath().normalize();
        Path projectRoot = absoluteDotIDEA.getParent();
        List<Map<String, Object>> sourceFolders = new ArrayList<>();
        addSourceFolder(sourceFolders, build.getSourcesPath(), projectRoot, absoluteDotIDEA, false);
        addSourceFolder(sourceFolders, build.getResourcesPath(), projectRoot, absoluteDotIDEA, false);
        addSourceFolder(sourceFolders, build.getTestSourcesPath(), projectRoot, absoluteDotIDEA, true);
        addSourceFolder(sourceFolders, build.getTestResourcesPath(), projectRoot, absoluteDotIDEA, true);

        List<String> libraryNames = new ArrayList<>();
        Map<String, Set<BuildScript.Dependency>> libraries = build.getLibraries();
        if (libraries != null) {
            libraries.keySet().stream()
                    .filter(name -> name != null && !name.isBlank())
                    .filter(name -> libraries.get(name) != null && !libraries.get(name).isEmpty())
                    .sorted()
                    .forEach(libraryNames::add);
        }

        PebbleEngine engine = new PebbleEngine.Builder()
                .loader(new ClasspathLoader(getClass().getClassLoader()))
                .build();
        PebbleTemplate template = engine.getTemplate(TEMPLATE);
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            template.evaluate(writer, Map.of(
                    "sourceFolders", sourceFolders,
                    "libraryNames", libraryNames
            ));
        }
    }

    private void addSourceFolder(List<Map<String, Object>> sourceFolders, Path sourcePath,
                                 Path projectRoot, Path dotIDEA, boolean testSource) {
        if (sourcePath == null) {
            return;
        }
        Path target = sourcePath.isAbsolute()
                ? sourcePath.normalize()
                : projectRoot.resolve(sourcePath).normalize();
        String relativePath = dotIDEA.getParent().relativize(target).toString().replace('\\', '/');
        String url = "file://$MODULE_DIR$/";
        if (relativePath.isEmpty()) {
            url = "file://$MODULE_DIR$";
        } else {
            url += relativePath;
        }
        sourceFolders.add(Map.of(
                "url", url,
                "testSource", testSource
        ));
    }

}
