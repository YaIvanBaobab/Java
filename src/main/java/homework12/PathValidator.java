package homework12;

import java.nio.file.Path;

public class PathValidator {
    public static Path resolveSafe(Path baseDir, String relativeFile) {
        // реализуйте согласно требованиям
        if (baseDir == null || relativeFile == null || relativeFile.isBlank()) {
            return null;
        }
        Path result = baseDir.resolve(relativeFile).normalize();
        if (!result.startsWith(baseDir.normalize())) {
            return null;
        }
        return result;
    }

    public static void main(String[] args) {
        Path base = Path.of("workspace", "reports").toAbsolutePath().normalize();
        System.out.println(resolveSafe(base, "2026/q1.txt"));      // Ожидаем: .../workspace/reports/2026/q1.txt
        System.out.println(resolveSafe(base, "../../etc/passwd")); // Ожидаем: null
    }
}
