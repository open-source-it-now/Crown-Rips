package io.sentry.internal.modules;

import io.sentry.ILogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7470a extends AbstractC7473d {

    /* JADX INFO: renamed from: e */
    private final List f29195e;

    public C7470a(List list, ILogger iLogger) {
        super(iLogger);
        this.f29195e = list;
    }

    @Override // io.sentry.internal.modules.AbstractC7473d
    /* JADX INFO: renamed from: b */
    protected Map mo31200b() {
        TreeMap treeMap = new TreeMap();
        Iterator it = this.f29195e.iterator();
        while (it.hasNext()) {
            Map mapMo32291a = ((InterfaceC7471b) it.next()).mo32291a();
            if (mapMo32291a != null) {
                treeMap.putAll(mapMo32291a);
            }
        }
        return treeMap;
    }
}
