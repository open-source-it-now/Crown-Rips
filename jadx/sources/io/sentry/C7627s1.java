package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.s1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7627s1 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private C7574x f29747a;

    /* JADX INFO: renamed from: b */
    private Map f29748b;

    /* JADX INFO: renamed from: io.sentry.s1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7627s1 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7627s1 c7627s1 = new C7627s1();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("profiler_id")) {
                    C7574x c7574x = (C7574x) interfaceC7478j1.mo32308d1(iLogger, new C7574x.a());
                    if (c7574x != null) {
                        c7627s1.f29747a = c7574x;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7627s1.m33249b(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7627s1;
        }
    }

    public C7627s1() {
        this(C7574x.f29569b);
    }

    /* JADX INFO: renamed from: b */
    public void m33249b(Map map) {
        this.f29748b = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7627s1) {
            return this.f29747a.equals(((C7627s1) obj).f29747a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29747a);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("profiler_id").mo32394i(iLogger, this.f29747a);
        Map map = this.f29748b;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29748b.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7627s1(C7574x c7574x) {
        this.f29747a = c7574x;
    }

    public C7627s1(C7627s1 c7627s1) {
        this.f29747a = c7627s1.f29747a;
        Map mapM33363b = AbstractC7680c.m33363b(c7627s1.f29748b);
        if (mapM33363b != null) {
            this.f29748b = mapM33363b;
        }
    }
}
