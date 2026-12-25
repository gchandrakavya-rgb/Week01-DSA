import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;
import javax.tools.ToolProvider;

/** Run from the Week01-DSA folder:  java tests/RunTests.java */
public class RunTests {
    public static void main(String[] args) throws Exception {
        Path out = Files.createTempDirectory("week01");
        String[] blocks = Files.readString(Path.of("tests/cases.txt")).replace("\r", "").split("(?m)^=== ");
        int passed = 0;
        int total = 0;
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        for (String block : blocks) {
            if (block.isBlank()) continue;
            String name = block.substring(0, block.indexOf('\n'));
            String rest = block.substring(block.indexOf("--- input\n") + 10);
            int split = rest.indexOf("\n--- expected\n");
            String input = rest.substring(0, split) + "\n";
            String expected = normalize(rest.substring(split + 14));
            String cls = name.substring(name.indexOf('/') + 1);
            if (!new File(out.toFile(), cls + ".class").exists()) {
                int code = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                        "-source", "17", "-target", "17", "-Xlint:-options", "-d", out.toString(), name + ".java");
                if (code != 0) throw new IllegalStateException("Compilation failed: " + name);
            }
            Path in = Files.writeString(out.resolve("in.txt"), input);
            Process p = new ProcessBuilder(java, "-cp", out.toString(), cls)
                    .redirectInput(in.toFile()).redirectErrorStream(true).start();
            String actual = normalize(new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8));
            p.waitFor();
            total++;
            if (actual.equals(expected) && p.exitValue() == 0) {
                passed++;
                System.out.println("PASS " + name);
            } else {
                System.out.println("FAIL " + name + "\n input: " + input + " expected: " + expected + "\n actual: " + actual);
            }
        }
        System.out.println("Passed " + passed + "/" + total);
        if (passed != total) System.exit(1);
    }

    // Ignore input prompts (lines starting with "Enter") and trailing spaces.
    private static String normalize(String s) {
        return s.replace("\r", "").lines().filter(l -> !l.startsWith("Enter"))
                .map(String::stripTrailing).collect(Collectors.joining("\n")).strip();
    }
}
