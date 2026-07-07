package org.cubectl.gateway.status;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    private final String applicationName;
    private final BuildProperties buildProperties;

    public StatusController(
            @Value("${spring.application.name:gateway}") String applicationName,
            BuildProperties buildProperties
    ) {
        this.applicationName = applicationName;
        this.buildProperties = buildProperties;
    }

    @GetMapping("/health")
    public ResponseEntity<HealthResponse> health() {
        return ResponseEntity.ok(new HealthResponse("up"));
    }

    @GetMapping("/status")
    public ResponseEntity<StatusResponse> status() {
        return ResponseEntity.ok(new StatusResponse(applicationName, "up", Instant.now()));
    }

    @GetMapping("/version")
    public ResponseEntity<VersionResponse> version() {
        return ResponseEntity.ok(new VersionResponse(
                applicationName,
                buildProperties.getVersion(),
                buildProperties.getTime()
        ));
    }

    public record HealthResponse(String status) {
    }

    public record StatusResponse(String service, String status, Instant checkedAt) {
    }

    public record VersionResponse(String service, String version, Instant buildTime) {
    }
}
