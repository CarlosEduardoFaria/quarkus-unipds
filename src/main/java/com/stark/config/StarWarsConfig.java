package com.stark.config;

import io.smallrye.config.ConfigMapping;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ConfigMapping(prefix = "swapi")
public interface StarWarsConfig {

    String url();
}
