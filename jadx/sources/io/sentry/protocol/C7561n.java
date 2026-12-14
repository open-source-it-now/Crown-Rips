package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7561n implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29510a;

    /* JADX INFO: renamed from: b */
    private String f29511b;

    /* JADX INFO: renamed from: c */
    private String f29512c;

    /* JADX INFO: renamed from: d */
    private String f29513d;

    /* JADX INFO: renamed from: e */
    private String f29514e;

    /* JADX INFO: renamed from: f */
    private Boolean f29515f;

    /* JADX INFO: renamed from: i */
    private Map f29516i;

    /* JADX INFO: renamed from: io.sentry.protocol.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7561n mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7561n c7561n = new C7561n();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "rooted":
                        c7561n.f29515f = interfaceC7478j1.mo32302M0();
                        break;
                    case "raw_description":
                        c7561n.f29512c = interfaceC7478j1.mo32309f0();
                        break;
                    case "name":
                        c7561n.f29510a = interfaceC7478j1.mo32309f0();
                        break;
                    case "build":
                        c7561n.f29513d = interfaceC7478j1.mo32309f0();
                        break;
                    case "version":
                        c7561n.f29511b = interfaceC7478j1.mo32309f0();
                        break;
                    case "kernel_version":
                        c7561n.f29514e = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7561n.m32869l(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7561n;
        }
    }

    public C7561n() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7561n.class == obj.getClass()) {
            C7561n c7561n = (C7561n) obj;
            if (AbstractC7706w.m33456a(this.f29510a, c7561n.f29510a) && AbstractC7706w.m33456a(this.f29511b, c7561n.f29511b) && AbstractC7706w.m33456a(this.f29512c, c7561n.f29512c) && AbstractC7706w.m33456a(this.f29513d, c7561n.f29513d) && AbstractC7706w.m33456a(this.f29514e, c7561n.f29514e) && AbstractC7706w.m33456a(this.f29515f, c7561n.f29515f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public String m32864g() {
        return this.f29510a;
    }

    /* JADX INFO: renamed from: h */
    public void m32865h(String str) {
        this.f29513d = str;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29510a, this.f29511b, this.f29512c, this.f29513d, this.f29514e, this.f29515f);
    }

    /* JADX INFO: renamed from: i */
    public void m32866i(String str) {
        this.f29514e = str;
    }

    /* JADX INFO: renamed from: j */
    public void m32867j(String str) {
        this.f29510a = str;
    }

    /* JADX INFO: renamed from: k */
    public void m32868k(Boolean bool) {
        this.f29515f = bool;
    }

    /* JADX INFO: renamed from: l */
    public void m32869l(Map map) {
        this.f29516i = map;
    }

    /* JADX INFO: renamed from: m */
    public void m32870m(String str) {
        this.f29511b = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29510a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29510a);
        }
        if (this.f29511b != null) {
            interfaceC7484k1.mo32397l("version").mo32388c(this.f29511b);
        }
        if (this.f29512c != null) {
            interfaceC7484k1.mo32397l("raw_description").mo32388c(this.f29512c);
        }
        if (this.f29513d != null) {
            interfaceC7484k1.mo32397l("build").mo32388c(this.f29513d);
        }
        if (this.f29514e != null) {
            interfaceC7484k1.mo32397l("kernel_version").mo32388c(this.f29514e);
        }
        if (this.f29515f != null) {
            interfaceC7484k1.mo32397l("rooted").mo32395j(this.f29515f);
        }
        Map map = this.f29516i;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29516i.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7561n(C7561n c7561n) {
        this.f29510a = c7561n.f29510a;
        this.f29511b = c7561n.f29511b;
        this.f29512c = c7561n.f29512c;
        this.f29513d = c7561n.f29513d;
        this.f29514e = c7561n.f29514e;
        this.f29515f = c7561n.f29515f;
        this.f29516i = AbstractC7680c.m33363b(c7561n.f29516i);
    }
}
