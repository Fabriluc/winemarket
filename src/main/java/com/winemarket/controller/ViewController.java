package com.winemarket.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/*
 This controller serves HTML templates placed under:
 src/main/resources/templates/Vistas/*.html

 Usage examples:
  - GET  /pages/home      -> returns templates/Vistas/home.html
  - GET  /               -> returns templates/Vistas/index.html (if exists)
  - GET  /ui/templates   -> returns JSON array of available template names (without .html)
*/
@Controller
public class ViewController {

    @GetMapping("/")
    public String index() {
        // try to serve Vistas/index.html if present
        return "Pages/index";
    }

    @GetMapping("/pages/{name}")
    public String page(@PathVariable String name) {
        return "Pages/" + name;
    }

    @GetMapping("/ui/templates")
    @ResponseBody
    public List<String> listTemplates() throws IOException {
        List<String> names = new ArrayList<>();
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        Resource[] resources = resolver.getResources("classpath:/templates/Pages/*.html");
        for (Resource r : resources) {
            String filename = r.getFilename();
            if (filename != null && filename.endsWith(".html")) {
                names.add(filename.substring(0, filename.length() - 5)); // remove .html
            }
        }
        return names;
    }
}
