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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LibraryXML implements OutputConfig {

    private static final String TEMPLATE = "org/sombriks/idealize/outputs/library.xml.peb";
    private final BuildScript build;

    public LibraryXML(BuildScript build) {
        this.build = build;
    }

    @Override
    public void output(Path dotIDEA, boolean force) throws IOException {
        Path outputFile = dotIDEA.resolve("library.xml");
        if (!force && Files.exists(outputFile)) {
            throw new IllegalArgumentException("File [%s] already exists".formatted(outputFile));
        }
        if (!Files.exists(dotIDEA)) {
            Files.createDirectories(dotIDEA);
        }
        if (!Files.exists(outputFile)) {
            Files.createFile(outputFile);
        }

        List<Map<String, Object>> libraries = new ArrayList<>();
        Map<String, Set<BuildScript.Dependency>> configuredLibraries = build.getLibraries();
        if (configuredLibraries != null) {
            for (Map.Entry<String, Set<BuildScript.Dependency>> entry : configuredLibraries.entrySet()) {
                if (entry.getKey() == null || entry.getKey().isBlank()
                        || entry.getValue() == null || entry.getValue().isEmpty()) {
                    continue;
                }

                List<Map<String, String>> dependencies = new ArrayList<>();
                for (BuildScript.Dependency dependency : entry.getValue()) {
                    if (dependency == null || dependency.getPath() == null
                            || dependency.getPath().isBlank()) {
                        continue;
                    }
                    dependencies.add(Map.of("url", jarUrl(dependency.getPath())));
                }
                if (dependencies.isEmpty()) {
                    continue;
                }

                Map<String, Object> library = new HashMap<>();
                library.put("name", entry.getKey());
                library.put("dependencies", dependencies);
                libraries.add(library);
            }
        }

        PebbleEngine engine = new PebbleEngine.Builder()
                .loader(new ClasspathLoader(getClass().getClassLoader()))
                .build();
        PebbleTemplate template = engine.getTemplate(TEMPLATE);
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            template.evaluate(writer, Map.of("libraries", libraries));
        }
    }

    static String jarUrl(String jarPath) {
        Path path = Path.of(jarPath).toAbsolutePath().normalize();
        String url = path.toUri().toString();
        return "jar:" + url + "!/";
    }

}
