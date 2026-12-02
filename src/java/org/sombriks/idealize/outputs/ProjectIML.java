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

        List<Map<String, Object>> libraries = new ArrayList<>();
        Map<String, Set<BuildScript.Dependency>> configuredLibraries = build.getLibraries();
        if (configuredLibraries != null) {
            configuredLibraries.keySet().stream()
                    .filter(name -> name != null && !name.isBlank())
                    .filter(name -> configuredLibraries.get(name) != null
                            && !configuredLibraries.get(name).isEmpty())
                    .sorted()
                    .forEach(name -> {
                        List<Map<String, String>> dependencies = new ArrayList<>();
                        for (BuildScript.Dependency dependency : configuredLibraries.get(name)) {
                            if (dependency == null || dependency.getPath() == null
                                    || dependency.getPath().isBlank()) {
                                continue;
                            }
                            dependencies.add(Map.of("url", jarUrl(projectRoot, dependency.getPath())));
                        }
                        if (!dependencies.isEmpty()) {
                            Map<String, Object> library = new java.util.HashMap<>();
                            library.put("name", name);
                            library.put("dependencies", dependencies);
                            libraries.add(library);
                        }
                    });
        }

        PebbleEngine engine = new PebbleEngine.Builder()
                .loader(new ClasspathLoader(getClass().getClassLoader()))
                .build();
        PebbleTemplate template = engine.getTemplate(TEMPLATE);
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            template.evaluate(writer, Map.of(
                    "sourceFolders", sourceFolders,
                    "libraries", libraries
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

    private String jarUrl(Path projectRoot, String jarPath) {
        Path target = Path.of(jarPath).toAbsolutePath().normalize();
        Path relative = projectRoot.relativize(target);
        if (!relative.startsWith("..") && !relative.isAbsolute()) {
            return "jar://$PROJECT_DIR$/"
                    + relative.toString().replace('\\', '/')
                    + "!/";
        }
        return "jar://" + target.toString().replace('\\', '/') + "!/";
    }

}
