package org.sombriks.idealize.outputs;

import java.io.IOException;
import java.nio.file.Path;

public interface OutputConfig {
    void output(Path dotIDEA, boolean force) throws IOException;
}
