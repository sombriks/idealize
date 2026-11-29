package org.sombriks.idealize.outputs;

import java.nio.file.Path;

public interface OutputConfig {
    void output(Path dotIDEA, boolean force);
}
