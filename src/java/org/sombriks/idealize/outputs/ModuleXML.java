package org.sombriks.idealize.outputs;

import org.sombriks.idealize.buildscripts.BuildScript;

import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.ClasspathLoader;
import io.pebbletemplates.pebble.template.PebbleTemplate;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class ModuleXML implements OutputConfig {

    private static final String TEMPLATE = "org/sombriks/idealize/outputs/modules.xml.peb";

    private final BuildScript build;

    public ModuleXML(BuildScript build) {
        this.build = build;
    }

    @Override
    public void output(Path dotIDEA, boolean force) throws IOException {
        Path outputFile = dotIDEA.resolve("modules.xml");
        if(!force && Files.exists(outputFile)) {
            throw new IllegalArgumentException("File [%s] already exists".formatted(outputFile));
        }
        if(!Files.exists(dotIDEA)) {
            Files.createDirectories(dotIDEA);
        }
        if(!Files.exists(outputFile)) {
            Files.createFile(outputFile);
        }
        String projectName = build.getProjectName();
        if (projectName == null || projectName.isBlank()) {
            projectName = "project";
        }
        PebbleEngine engine = new PebbleEngine
                .Builder()
                .loader(new ClasspathLoader(getClass().getClassLoader()))
                .build();
        PebbleTemplate template = engine.getTemplate(TEMPLATE);
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            template.evaluate(writer, Map.of("projectName", projectName));
        }
    }
}
