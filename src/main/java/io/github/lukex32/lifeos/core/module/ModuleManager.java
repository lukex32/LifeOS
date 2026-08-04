package io.github.lukex32.lifeos.core.module;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModuleManager {
    private final Map<String, Module> modules = new LinkedHashMap<>();

    public void register(Module module) {
        modules.put(module.getId(), module);
    }

    public void initializeAll() {
        for (Module module : modules.values()) {
            module.initialize();
        }
    }

    public Module get(String id) {
        return modules.get(id);
    }
}
