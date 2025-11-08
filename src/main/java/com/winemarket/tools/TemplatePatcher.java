package com.winemarket.tools;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.stream.Stream;

public final class TemplatePatcher {
    public static void main(String[] args) throws IOException {
        Path pagesDir = Paths.get("src/main/resources/templates/Pages");
        if (args.length > 0) pagesDir = Paths.get(args[0]);
        if (!Files.isDirectory(pagesDir)) {
            System.err.println("No se encontró el directorio: " + pagesDir.toAbsolutePath());
            return;
        }
        try (Stream<Path> files = Files.list(pagesDir)) {
            files.filter(p -> p.toString().endsWith(".html")).forEach(TemplatePatcher::process);
        }
        System.out.println("Proceso completado.");
    }

    private static void process(Path file) {
        try {
            String src = Files.readString(file, StandardCharsets.UTF_8);
            if (src.contains("layout :: layout")) {
                System.out.println("[SKIP] Ya usa layout: " + file.getFileName());
                return;
            }
            // extraer title
            String title = extractBetween(src, "<title", "</title>");
            if (title == null) {
                // intentar <head><title>...</title>
                title = extractBetween(src, "<head", "</head>");
                title = title != null ? extractBetween(title, "<title", "</title>") : null;
            }
            if (title != null) {
                // quitar atributos si hay <title attr>...
                int idx = title.indexOf('>');
                if (idx >= 0 && idx < title.length()-1) title = title.substring(idx+1).trim();
                title = title.replaceAll("[\\r\\n]+", " ").trim();
            }

            // extraer body innerHTML
            String body = extractBetween(src, "<body", "</body>");
            if (body != null) {
                int idx = body.indexOf('>');
                if (idx >= 0 && idx < body.length()-1) body = body.substring(idx+1);
            } else {
                // fallback: usar todo el archivo como body
                body = src;
            }

            if (title == null || title.isBlank()) {
                String name = file.getFileName().toString();
                title = name.endsWith(".html") ? name.substring(0, name.length()-5) : name;
                // capitalizar primera letra
                if (!title.isBlank()) title = title.substring(0,1).toUpperCase() + title.substring(1);
            }

            // crear backup
            Path backup = file.resolveSibling(file.getFileName().toString() + ".bak");
            if (!Files.exists(backup)) Files.writeString(backup, src, StandardCharsets.UTF_8);

            String out = buildWrapped(title, body);
            Files.writeString(file, out, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE);
            System.out.println("[PATCH] Actualizado: " + file.getFileName());
        } catch (Exception e) {
            System.err.println("[ERROR] " + file.getFileName() + " -> " + e.getMessage());
        }
    }

    private static String extractBetween(String src, String openTagStart, String closeTag) {
        int start = src.toLowerCase().indexOf(openTagStart.toLowerCase());
        if (start < 0) return null;
        int openEnd = src.indexOf('>', start);
        if (openEnd < 0) return null;
        int end = src.toLowerCase().indexOf(closeTag.toLowerCase(), openEnd);
        if (end < 0) return null;
        return src.substring(start, end + closeTag.length());
    }

    private static String buildWrapped(String title, String bodyHtml) {
        String safeTitle = escapeHtml(title);
        return "<!DOCTYPE html>\n"
             + "<html xmlns:th=\"http://www.thymeleaf.org\">\n"
             + "  <th:block th:replace=\"layout :: layout (~{::title}, ~{::content})\">\n"
             + "    <title th:fragment=\"title\">" + safeTitle + "</title>\n\n"
             + "    <div th:fragment=\"content\">\n"
             + bodyHtml + "\n"
             + "    </div>\n"
             + "  </th:block>\n"
             + "</html>\n";
    }

    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}
