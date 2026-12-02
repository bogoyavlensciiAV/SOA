package jpchs.dop.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SessionController {

    @Value("${server.port}")
    private int port;

    @GetMapping("/counter")
    public Map<String, Object> counter(HttpSession session) {

        var count = (Integer) session.getAttribute("count");

        if (count == null) {
            count = 0;
        }

        session.setAttribute("count", ++count);

        return Map.of(
                "port", port,
                "sessionId", session.getId(),
                "count", count
        );
    }
}