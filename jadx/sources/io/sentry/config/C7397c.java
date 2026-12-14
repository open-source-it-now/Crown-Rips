package io.sentry.config;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.config.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7397c implements InterfaceC7400f {

    /* JADX INFO: renamed from: a */
    private final List f29052a;

    public C7397c(List list) {
        this.f29052a = list;
    }

    @Override // io.sentry.config.InterfaceC7400f
    public Map getMap(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = this.f29052a.iterator();
        while (it.hasNext()) {
            concurrentHashMap.putAll(((InterfaceC7400f) it.next()).getMap(str));
        }
        return concurrentHashMap;
    }

    @Override // io.sentry.config.InterfaceC7400f
    public String getProperty(String str) {
        Iterator it = this.f29052a.iterator();
        while (it.hasNext()) {
            String property = ((InterfaceC7400f) it.next()).getProperty(str);
            if (property != null) {
                return property;
            }
        }
        return null;
    }
}
