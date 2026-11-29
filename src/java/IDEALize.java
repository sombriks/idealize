//JAVA 25+
//GAV org.sombriks:idealize:0.0.1-SNAPSHOT
//DEPS info.picocli:picocli:4.7.7
//SOURCES **/*.java
//FILES ../resources

public class IDEALize {
    public static void main(String... args) {
        String arg = "";
        if (args.length != 0) {
            arg = args[0];
        }
        var result = switch (arg) {
            case "--test" -> {
                // run test cases instead
                yield 0;
            }
            default -> {
                yield org.sombriks.idealize.Assimilator.execute(args);
            }
        };
        System.exit(result);
    }
}
