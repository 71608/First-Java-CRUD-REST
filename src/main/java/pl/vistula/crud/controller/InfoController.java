package pl.vistula.crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * GET /api/info - public endpoint (no authentication) with app information.
 */
@RestController
public class InfoController {

    // Vistula student ID
    private static final String STUDENT_ID = "71608";

    @GetMapping("/api/info")
    public Map<String, String> info() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", STUDENT_ID);
        info.put("applicationName", "First-Java-CRUD-REST");
        info.put("version", "1.0.0");
        return info;
    }
}
