package org.cubectl.gateway.status

import org.springframework.boot.info.BuildProperties
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class StatusController(
    private val buildProperties: BuildProperties,
) {

    @GetMapping("/health")
    fun health(): Map<String, String> = mapOf("status" to "UP")

    @GetMapping("/status")
    fun status(): StatusResponse = StatusResponse("gateway", "UP")

    @GetMapping("/version")
    fun version(): VersionResponse = VersionResponse(buildProperties.version ?: "0.0.1-SNAPSHOT")

    data class StatusResponse(
        val service: String,
        val status: String,
    )

    data class VersionResponse(
        val version: String,
    )
}
