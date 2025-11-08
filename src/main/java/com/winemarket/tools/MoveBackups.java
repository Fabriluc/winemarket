package com.winemarket.tools;

import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

/**
 * Mueve todos los archivos *.bak encontrados en:
 *  - src/main/resources/templates/**
 *  - target/classes/templates/**
 * hacia backups/templates/... preservando la estructura relativa.
 *
 * Uso (desde la raíz del proyecto):
 *  - ejecutar en IDE o:
 *    mvn -q -Dexec.mainClass="com.winemarket.tools.MoveBackups" exec:java
 */
public final class MoveBackups {
    public static void main(String[] args) throws IOException {
        Path projectRoot = Paths.get("").toAbsolutePath();
        Path backupsRoot = projectRoot.resolve("backups/templates");
        Files.createDirectories(backupsRoot);

        Path[] scanDirs = new Path[] {
            projectRoot.resolve("src/main/resources/templates"),
            projectRoot.resolve("target/classes/templates")
        };

        int moved = 0;
        for (Path dir : scanDirs) {
            if (!Files.exists(dir)) continue;
            try (Stream<Path> files = Files.walk(dir)) {
                files.filter(p -> p.getFileName().toString().endsWith(".bak"))
                     .forEach(p -> {
                         try {
                             Path rel = dir.relativize(p);
                             Path dest = backupsRoot.resolve(rel);
                             Files.createDirectories(dest.getParent());
                             Files.move(p, dest, StandardCopyOption.REPLACE_EXISTING);
                             System.out.println("Moved: " + p + " -> " + dest);
                             // increment moved count via side-effect is avoided here; just print
                         } catch (IOException ex) {
                             System.err.println("Failed to move " + p + ": " + ex.getMessage());
                         }
                     });
            }
        }
        System.out.println("Backup move completed. Rebuild the project to refresh target/ if needed.");
    }
}
