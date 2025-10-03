import java.nio.file.*;
import java.nio.charset.StandardCharsets;

class FileLogger  implements Logger {
    public void write(String path, String msg) {
        try {
            Files.write(Paths.get(path), (msg + "\n").getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String readAll(String path) {
        try {
            return Files.readString(Paths.get(path), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}