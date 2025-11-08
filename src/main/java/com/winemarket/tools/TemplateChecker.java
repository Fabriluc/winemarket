package com.winemarket.tools;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Escanea src/main/resources/templates recursively y reporta:
 *  - archivos sin uso de layout :: layout
 *  - archivos que contienen tags <html>, <head>, <body> o </html>
 *  - archivos que contienen tailwind CDN o tailwind.config
 *
 * Uso:
 *   ejecutar en IDE o:
 *   mvn -q -Dexec.mainClass="com.winemarket.tools.TemplateChecker" exec:java
 */
public final class TemplateChecker {
    public static void main(String[] args) throws IOException {
        Path templates = Paths.get("src/main/resources/templates");
        if (!Files.isDirectory(templates)) {
            System.err.println("No se encontró templates en: " + templates.toAbsolutePath());
            return;
        }

        List<Path> files;
        try (Stream<Path> s = Files.walk(templates)) {
            files = s.filter(p -> p.toString().endsWith(".html")).collect(Collectors.toList());
        }

        List<Path> noLayout = new ArrayList<>();
        Map<Path, List<String>> issues = new LinkedHashMap<>();

        for (Path f : files) {
            String content = Files.readString(f, StandardCharsets.UTF_8).toLowerCase();
            List<String> fileIssues = new ArrayList<>();
            if (!content.contains("layout :: layout")) {
                noLayout.add(f);
                fileIssues.add("NO_LAYOUT");
            }
            if (content.contains("<html") || content.contains("</html") || content.contains("<head") || content.contains("<body")) {
                fileIssues.add("HAS_HTML_HEAD_BODY");
            }
            if (content.contains("cdn.tailwindcss.com") || content.contains("tailwind.config") || content.contains("tailwind.config =")) {
                fileIssues.add("TAILWIND_INLINE");
            }
            if (!fileIssues.isEmpty()) issues.put(f, fileIssues);
        }

        System.out.println("=== TemplateChecker report ===");
        System.out.println("Total templates scanned: " + files.size());
        System.out.println();

        if (!noLayout.isEmpty()) {
            System.out.println("Templates WITHOUT layout :: layout (consider patching):");
            noLayout.forEach(p -> System.out.println("  - " + p));
            System.out.println();
        }

        if (!issues.isEmpty()) {
            System.out.println("Files with issues:");
            issues.forEach((p, its) -> {
                System.out.println("  - " + p + " -> " + String.join(", ", its));
            });
        } else {
            System.out.println("No issues detected.");
        }

        System.out.println("\nRecommendation: run MoveBackups to move .bak files, then manually patch files listed above or ask me to auto-patch selected files.");
    }
}
