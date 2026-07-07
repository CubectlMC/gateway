package org.cubectl.gateway.status

import org.springframework.boot.info.BuildProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.time.Instant
import java.util.Properties

@Configuration
class BuildPropertiesConfig {

    @Bean
    fun buildProperties(): BuildProperties =
        BuildProperties(
            Properties().apply {
                setProperty("name", "gateway")
                setProperty("version", "0.0.1-SNAPSHOT")
                setProperty("time", Instant.EPOCH.toString())
            }
        )
}
