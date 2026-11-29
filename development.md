# Development

details about project daily tasks

## Initial setup

```bash
mkdir -p src/{java,resources}
mkdir -p src/java/org/sombriks/idealize/{actions,buildscripts,outputs}
mkdir -p src/resources/org/sombriks/idealize/outputs
touch src/resources/org/sombriks/idealize/outputs/library.xml.peb
touch src/resources/org/sombriks/idealize/outputs/misc.xml.peb
touch src/resources/org/sombriks/idealize/outputs/modules.xml.peb
touch src/resources/org/sombriks/idealize/outputs/project.iml.peb
touch src/java/org/sombriks/idealize/Assimilator.java
touch src/java/org/sombriks/idealize/actions/DigestScript.java
touch src/java/org/sombriks/idealize/actions/DigestScriptTest.java
touch src/java/org/sombriks/idealize/buildscripts/MavenPom.java
touch src/java/org/sombriks/idealize/buildscripts/GradleBuild.java
touch src/java/org/sombriks/idealize/buildscripts/JbangRoot.java
touch src/java/org/sombriks/idealize/outputs/LibraryXML.java
touch src/java/org/sombriks/idealize/outputs/MiscXML.java
touch src/java/org/sombriks/idealize/outputs/ModuleXML.java
touch src/java/org/sombriks/idealize/outputs/ProjectIML.java
jbang init \
--java 25+ \
--deps info.picocli:picocli:4.7.7,\
io.pebbletemplates:pebble:4.2.0,\
org.junit.jupiter:junit-jupiter:6.1.3,\
org.junit.platform:junit-platform-console:6.1.3 \
src/java/IDEALize.java
jbang alias add --name idealize --file . src/java/IDEALize.java
jbang alias add --name test --file . src/java/IDEALize.java -- --test
```

## Testing

```bash
./jbang test@.
```

## Noteworthy

- the `jbang-catalog.json` is a good way to mark the project root in a scenario 
  where several jbang scripts can dwell side by side.
