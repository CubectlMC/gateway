package org.cubectl.gateway

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.env.Environment

@SpringBootTest
class GatewayRouteConfigurationTests @Autowired constructor(
    private val environment: Environment,
) {

    @Test
    fun `instance service route covers MVP endpoints`() {
        assertEquals(
            "instance-service",
            environment.getProperty("spring.cloud.gateway.server.webmvc.routes[1].id"),
        )
        assertFalse(environment.getProperty("spring.cloud.gateway.server.webmvc.routes[1].uri").isNullOrBlank())
        assertEquals(
            "Path=/api/v1/instances/**,/api/v1/admin/resources",
            environment.getProperty("spring.cloud.gateway.server.webmvc.routes[1].predicates[0]"),
        )
    }

    @Test
    fun `gateway configuration does not remove authorization header`() {
        val routeFilters = generateSequence(0) { index -> index + 1 }
            .map { index -> environment.getProperty("spring.cloud.gateway.server.webmvc.routes[1].filters[$index]") }
            .takeWhile { filter -> filter != null }
            .filterNotNull()
            .toList()
        val defaultFilters = generateSequence(0) { index -> index + 1 }
            .map { index -> environment.getProperty("spring.cloud.gateway.server.webmvc.default-filters[$index]") }
            .takeWhile { filter -> filter != null }
            .filterNotNull()
            .toList()
        val filters = routeFilters + defaultFilters

        assertTrue(filters.isEmpty())
        assertFalse(filters.any { filter -> filter.contains("Authorization", ignoreCase = true) })
    }
}
