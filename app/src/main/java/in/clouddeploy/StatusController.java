
package in.clouddeploy;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
            "service", "CloudDeploy API",
            "status", "running",
            "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/api/status")
    public Map<String, Object> apiStatus() {
        return Map.of(
            "service", "CloudDeploy API",
            "status", "running",
            "timestamp", Instant.now().toString()
        );
    }
}