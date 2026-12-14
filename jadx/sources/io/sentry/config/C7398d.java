package io.sentry.config;

import io.sentry.util.AbstractC7671D;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.config.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7398d implements InterfaceC7400f {
    C7398d() {
    }

    /* JADX INFO: renamed from: g */
    private String m32035g(String str) {
        return "SENTRY_" + str.replace(".", "_").replace("-", "_").toUpperCase(Locale.ROOT);
    }

    @Override // io.sentry.config.InterfaceC7400f
    public Map getMap(String str) {
        String strM33344f;
        String str2 = m32035g(str) + "_";
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : System.getenv().entrySet()) {
            String key = entry.getKey();
            if (key.startsWith(str2) && (strM33344f = AbstractC7671D.m33344f(entry.getValue(), "\"")) != null) {
                concurrentHashMap.put(key.substring(str2.length()).toLowerCase(Locale.ROOT), strM33344f);
            }
        }
        return concurrentHashMap;
    }

    @Override // io.sentry.config.InterfaceC7400f
    public String getProperty(String str) {
        return AbstractC7671D.m33344f(System.getenv(m32035g(str)), "\"");
    }
}
