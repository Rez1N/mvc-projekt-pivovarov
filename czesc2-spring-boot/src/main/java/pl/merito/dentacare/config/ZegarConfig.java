package pl.merito.dentacare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/** Zegar jako bean – w testach można go podmienić, żeby "dzisiaj" było stałą datą. */
@Configuration
public class ZegarConfig {

    @Bean
    public Clock zegar() {
        return Clock.systemDefaultZone();
    }
}
