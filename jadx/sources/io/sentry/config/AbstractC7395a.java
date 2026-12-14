package io.sentry.config;

import io.sentry.util.AbstractC7671D;
import io.sentry.util.AbstractC7706w;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7395a implements InterfaceC7400f {

    /* JADX INFO: renamed from: a */
    private final String f29047a;

    /* JADX INFO: renamed from: b */
    private final Properties f29048b;

    protected AbstractC7395a(String str, Properties properties) {
        this.f29047a = (String) AbstractC7706w.m33458c(str, "prefix is required");
        this.f29048b = (Properties) AbstractC7706w.m33458c(properties, "properties are required");
    }

    @Override // io.sentry.config.InterfaceC7400f
    public Map getMap(String str) {
        String str2 = this.f29047a + str + ".";
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f29048b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str3 = (String) entry.getKey();
                if (str3.startsWith(str2)) {
                    map.put(str3.substring(str2.length()), AbstractC7671D.m33344f((String) entry.getValue(), "\""));
                }
            }
        }
        return map;
    }

    @Override // io.sentry.config.InterfaceC7400f
    public String getProperty(String str) {
        return AbstractC7671D.m33344f(this.f29048b.getProperty(this.f29047a + str), "\"");
    }

    protected AbstractC7395a(Properties properties) {
        this("", properties);
    }
}
