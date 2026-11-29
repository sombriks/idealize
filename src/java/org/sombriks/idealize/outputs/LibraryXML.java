package org.sombriks.idealize.outputs;

import org.sombriks.idealize.buildscripts.BuildScript;

import java.nio.file.Path;

public class LibraryXML implements OutputConfig{

    private final BuildScript build;

    public LibraryXML(BuildScript build) {
        this.build = build;
    }

    @Override
    public void output(Path dotIDEA, boolean force) {

    }
}
