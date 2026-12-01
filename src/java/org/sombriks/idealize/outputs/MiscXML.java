package org.sombriks.idealize.outputs;

import org.sombriks.idealize.buildscripts.BuildScript;

import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.ClasspathLoader;
import io.pebbletemplates.pebble.template.PebbleTemplate;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class MiscXML implements OutputConfig {

    private static final String TEMPLATE = "org/sombriks/idealize/outputs/misc.xml.peb";
    private final BuildScript build;

    public MiscXML(BuildScript build) {
        this.build = build;
    }

    @Override
    public void output(Path dotIDEA, boolean force) throws IOException {
        Path outputFile = dotIDEA.resolve("misc.xml");
        if (!force && Files.exists(outputFile)) {
            throw new IllegalArgumentException("File [%s] already exists".formatted(outputFile));
        }
        if (!Files.exists(dotIDEA)) {
            Files.createDirectories(dotIDEA);
        }
        if (!Files.exists(outputFile)) {
            Files.createFile(outputFile);
        }

        BuildScript.JvmDetails jvmDetails = build.getJvmDetails();
        Map<String, Object> context = new HashMap<>();
        context.put("hasJvmDetails", jvmDetails != null);

        if (jvmDetails != null && jvmDetails.getJavaVersion() != null
                && !jvmDetails.getJavaVersion().isBlank()) {
            String version = normalizeVersion(jvmDetails.getJavaVersion());
            context.put("languageLevel", languageLevel(version));
            context.put("jdkName", "JDK " + version);
        } else {
            context.put("hasJvmDetails", false);
        }

        PebbleEngine engine = new PebbleEngine.Builder()
                .loader(new ClasspathLoader(getClass().getClassLoader()))
                .build();
        PebbleTemplate template = engine.getTemplate(TEMPLATE);
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            template.evaluate(writer, context);
        }
    }

    static String normalizeVersion(String javaVersion) {
        String version = javaVersion.trim();
        int plusIndex = version.indexOf('+');
        if (plusIndex >= 0) {
            version = version.substring(0, plusIndex);
        }
        if (version.toLowerCase().startsWith("jdk ")) {
            version = version.substring(4).trim();
        }
        if (version.toLowerCase().startsWith("java ")) {
            version = version.substring(5).trim();
        }
        return version;
    }

    static String languageLevel(String version) {
        if (version.startsWith("1.") && version.length() > 2) {
            version = version.substring(2);
        }
        int dotIndex = version.indexOf('.');
        if (dotIndex >= 0) {
            version = version.substring(0, dotIndex);
        }
        return "JDK_" + version.replace('-', '_');
    }
}
