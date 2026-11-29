//JAVA 25+
//GAV org.sombriks:idealize:0.0.1-SNAPSHOT
//DEPS info.picocli:picocli:4.7.7
//DEPS io.pebbletemplates:pebble:4.2.0
//DEPS org.json:json:20250517
//DEPS org.junit.jupiter:junit-jupiter:6.1.3
//DEPS org.junit.platform:junit-platform-console:6.1.3
//SOURCES **/*.java
//FILES ../resources

public class IDEALize {
    public static void main(String... args) {
        if (args.length != 0 && "--test".equals(args[0])) {
            org.junit.platform.console.ConsoleLauncher.main("process", "--select-package", "org.sombriks.idealize");
        }
        System.exit(org.sombriks.idealize.Assimilator.execute(args));
    }
}
