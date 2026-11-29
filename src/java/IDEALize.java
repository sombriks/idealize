//JAVA 25+
//SOURCES **/*.java
//FILES ../resources

public class IDEALize {
    public static void main(String... args) {
        String arg = "";
        if (args.length != 0) {
            arg = args[0];
        }
        var result = switch (arg) {
            case "pom.xml" -> {
                System.out.println("Digesting maven pom ile...");
                yield 0;
            }
            case "build.gradle" -> {
                System.out.println("Digesting gradle build file...");
                yield 0;
            }
            case String s when s.endsWith(".java") -> {
                System.out.println("Digesting JBang script file...");
                yield 0;
            }
            default -> {
                System.err.println("Unknown build script: '%s'".formatted(arg));
                yield 1;
            }
        };
        System.exit(result);
    }
}
