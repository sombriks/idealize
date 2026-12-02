package org.sombriks.idealize.actions;

import org.junit.jupiter.api.Test;
import org.sombriks.idealize.buildscripts.BuildScript;
import org.sombriks.idealize.outputs.LibraryXML;
import org.sombriks.idealize.outputs.MiscXML;
import org.sombriks.idealize.outputs.ProjectIML;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DigestScriptTest {

    @Test
    void shouldOass() {
        assertTrue(true);
    }

    @Test
    void shouldGenerateMiscXmlWithJvmDetails() throws Exception {
        BuildScript build = new BuildScript() {
            @Override
            public BuildScript process() {
                return this;
            }

            @Override
            public Path getOriginalPath() {
                return null;
            }

            @Override
            public Path getSourcesPath() {
                return null;
            }

            @Override
            public Path getResourcesPath() {
                return null;
            }

            @Override
            public Path getTestSourcesPath() {
                return null;
            }

            @Override
            public Path getTestResourcesPath() {
                return null;
            }

            @Override
            public String getProjectName() {
                return "sample";
            }

            @Override
            public String getGroupId() {
                return null;
            }

            @Override
            public String getArtifactId() {
                return null;
            }

            @Override
            public String getVersion() {
                return null;
            }

            @Override
            public JvmDetails getJvmDetails() {
                return new JvmDetails() {
                    @Override
                    public String getJavaVersion() {
                        return "25+";
                    }

                    @Override
                    public String getJavaHome() {
                        return "/opt/jdk-25";
                    }
                };
            }

            @Override
            public Map<String, Set<Dependency>> getLibraries() {
                return Map.of();
            }
        };

        Path dotIDEA = Files.createTempDirectory("idealize-misc");
        new MiscXML(build).output(dotIDEA, false);

        String xml = Files.readString(dotIDEA.resolve("misc.xml"));
        assertTrue(xml.contains("languageLevel=\"JDK_25\""));
        assertTrue(xml.contains("project-jdk-name=\"JDK 25\""));
    }

    @Test
    void shouldGenerateLibraryXmlFromJarDependencies() throws Exception {
        BuildScript build = new BuildScript() {
            @Override
            public BuildScript process() {
                return this;
            }

            @Override
            public Path getOriginalPath() {
                return null;
            }

            @Override
            public Path getSourcesPath() {
                return null;
            }

            @Override
            public Path getResourcesPath() {
                return null;
            }

            @Override
            public Path getTestSourcesPath() {
                return null;
            }

            @Override
            public Path getTestResourcesPath() {
                return null;
            }

            @Override
            public String getProjectName() {
                return "sample";
            }

            @Override
            public String getGroupId() {
                return null;
            }

            @Override
            public String getArtifactId() {
                return null;
            }

            @Override
            public String getVersion() {
                return null;
            }

            @Override
            public JvmDetails getJvmDetails() {
                return null;
            }

            @Override
            public Map<String, Set<Dependency>> getLibraries() {
                Dependency dependency = new Dependency() {
                    @Override
                    public String getName() {
                        return "example";
                    }

                    @Override
                    public String getPath() {
                        return "/tmp/example.jar";
                    }
                };
                return Map.of("resolvedDependencies", Set.of(dependency));
            }
        };

        Path dotIDEA = Files.createTempDirectory("idealize-library");
        new LibraryXML(build).output(dotIDEA, false);

        String xml = Files.readString(dotIDEA.resolve("library.xml"));
        assertTrue(xml.contains("<library name=\"resolvedDependencies\">"));
        assertTrue(xml.contains("jar:file:///tmp/example.jar!/"));
    }

    @Test
    void shouldGenerateProjectImlFromSourcePathsAndLibraries() throws Exception {
        Path projectRoot = Files.createTempDirectory("idealize-iml");
        Files.createDirectories(projectRoot.resolve("src/main/java"));
        Files.createDirectories(projectRoot.resolve("src/test/java"));

        BuildScript build = new BuildScript() {
            @Override
            public BuildScript process() {
                return this;
            }

            @Override
            public Path getOriginalPath() {
                return projectRoot.resolve("pom.xml");
            }

            @Override
            public Path getSourcesPath() {
                return projectRoot.resolve("src/main/java");
            }

            @Override
            public Path getResourcesPath() {
                return null;
            }

            @Override
            public Path getTestSourcesPath() {
                return projectRoot.resolve("src/test/java");
            }

            @Override
            public Path getTestResourcesPath() {
                return null;
            }

            @Override
            public String getProjectName() {
                return "sample";
            }

            @Override
            public String getGroupId() {
                return null;
            }

            @Override
            public String getArtifactId() {
                return null;
            }

            @Override
            public String getVersion() {
                return null;
            }

            @Override
            public JvmDetails getJvmDetails() {
                return null;
            }

            @Override
            public Map<String, Set<Dependency>> getLibraries() {
                Dependency dependency = new Dependency() {
                    @Override
                    public String getName() {
                        return "example";
                    }

                    @Override
                    public String getPath() {
                        return projectRoot.resolve("lib/example.jar").toString();
                    }
                };
                return Map.of("resolvedDependencies", Set.of(dependency));
            }
        };

        Path dotIDEA = projectRoot.resolve(".idea");
        new ProjectIML(build).output(dotIDEA, false);

        String xml = Files.readString(dotIDEA.resolve("sample.iml"));
        assertTrue(xml.contains("<sourceFolder url=\"file://$MODULE_DIR$/../src/main/java\" isTestSource=\"false\" />"));
        assertTrue(xml.contains("<sourceFolder url=\"file://$MODULE_DIR$/../src/test/java\" isTestSource=\"true\" />"));
        assertTrue(xml.contains("<orderEntry type=\"module-library\" exported=\"\">"));
        assertTrue(xml.contains("<library name=\"resolvedDependencies\">"));
        assertTrue(xml.contains("jar://$PROJECT_DIR$/lib/example.jar!/"));
    }
}
