package core;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class DeviceState {

    //todo зашить все в .sh
    public static void clearApp(String packageName) {
        run("adb", "shell", "pm", "clear", packageName);
    }

    private static void run(String... cmd) {
        try {
            Process p = new ProcessBuilder(cmd)
                    .redirectErrorStream(true)
                    .start();

            StringBuilder out = new StringBuilder();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) out.append(line).append('\n');
            }

            boolean finished = p.waitFor(Duration.ofSeconds(15).toMillis(), java.util.concurrent.TimeUnit.MILLISECONDS);
            if (!finished) {
                p.destroyForcibly();
                throw new RuntimeException("Command timed out: " + String.join(" ", cmd));
            }

            if (p.exitValue() != 0) {
                throw new RuntimeException("Command failed: " + String.join(" ", cmd) + "\n" + out);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to run: " + String.join(" ", cmd), e);
        }
    }
}