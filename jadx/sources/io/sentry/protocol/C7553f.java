package io.sentry.protocol;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7553f implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29465a;

    /* JADX INFO: renamed from: b */
    private boolean f29466b;

    /* JADX INFO: renamed from: c */
    private Map f29467c;

    /* JADX INFO: renamed from: io.sentry.protocol.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7553f mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            Boolean boolMo32302M0 = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("result")) {
                    boolMo32302M0 = interfaceC7478j1.mo32302M0();
                } else if (strMo32320z0.equals("flag")) {
                    strMo32309f0 = interfaceC7478j1.mo32309f0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            if (strMo32309f0 == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"flag\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"flag\"", illegalStateException);
                throw illegalStateException;
            }
            if (boolMo32302M0 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"result\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"result\"", illegalStateException2);
                throw illegalStateException2;
            }
            C7553f c7553f = new C7553f(strMo32309f0, boolMo32302M0.booleanValue());
            c7553f.m32796c(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7553f;
        }
    }

    public C7553f(String str, boolean z10) {
        this.f29465a = str;
        this.f29466b = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m32794a() {
        return this.f29465a;
    }

    /* JADX INFO: renamed from: b */
    public Boolean m32795b() {
        return Boolean.valueOf(this.f29466b);
    }

    /* JADX INFO: renamed from: c */
    public void m32796c(Map map) {
        this.f29467c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7553f.class == obj.getClass()) {
            C7553f c7553f = (C7553f) obj;
            if (AbstractC7706w.m33456a(this.f29465a, c7553f.f29465a) && AbstractC7706w.m33456a(Boolean.valueOf(this.f29466b), Boolean.valueOf(c7553f.f29466b))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29465a, Boolean.valueOf(this.f29466b));
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("flag").mo32388c(this.f29465a);
        interfaceC7484k1.mo32397l("result").mo32390e(this.f29466b);
        Map map = this.f29467c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29467c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
