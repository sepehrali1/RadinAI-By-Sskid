package io.grpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class ConfiguratorRegistry {
    private static ConfiguratorRegistry instance;
    private List<Configurator> configurators = Collections.emptyList();
    private int configuratorsCallCountBeforeSet = 0;
    private boolean wasConfiguratorsSet;

    ConfiguratorRegistry() {
    }

    public static synchronized ConfiguratorRegistry getDefaultRegistry() {
        if (instance == null) {
            instance = new ConfiguratorRegistry();
        }
        return instance;
    }

    public synchronized void setConfigurators(List<? extends Configurator> list) {
        if (this.wasConfiguratorsSet) {
            throw new IllegalStateException("Configurators are already set");
        }
        this.configurators = Collections.unmodifiableList(new ArrayList(list));
        this.wasConfiguratorsSet = true;
    }

    public synchronized List<Configurator> getConfigurators() {
        if (!this.wasConfiguratorsSet) {
            this.configuratorsCallCountBeforeSet++;
        }
        return this.configurators;
    }

    public synchronized int getConfiguratorsCallCountBeforeSet() {
        return this.configuratorsCallCountBeforeSet;
    }

    public synchronized boolean wasSetConfiguratorsCalled() {
        return this.wasConfiguratorsSet;
    }
}
