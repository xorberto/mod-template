package com.example.examplemod.config;

import io.github.xorberto.configbuilder.ConfigBuilder;
import io.github.xorberto.configbuilder.entry.ConfigEntry;

public class ModConfig {
    public final ConfigEntry<Boolean> enabled;
    public final ConfigEntry<Integer> exampleValue;

    public ModConfig(ConfigBuilder builder) {
        builder.header("ExampleMod configuration");
        this.enabled = builder.booleanEntry("enabled", true).comment("Whether ExampleMod features are enabled");
        this.exampleValue = builder.integerEntry("example_value", 10, 0, 100).comment("An example integer value between 0 and 100");
    }
}
