package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7576z implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29574a;

    /* JADX INFO: renamed from: b */
    private String f29575b;

    /* JADX INFO: renamed from: c */
    private String f29576c;

    /* JADX INFO: renamed from: d */
    private Map f29577d;

    /* JADX INFO: renamed from: io.sentry.protocol.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7576z mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7576z c7576z = new C7576z();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "raw_description":
                        c7576z.f29576c = interfaceC7478j1.mo32309f0();
                        break;
                    case "name":
                        c7576z.f29574a = interfaceC7478j1.mo32309f0();
                        break;
                    case "version":
                        c7576z.f29575b = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7576z.m32963g(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7576z;
        }
    }

    public C7576z() {
    }

    /* JADX INFO: renamed from: d */
    public String m32960d() {
        return this.f29574a;
    }

    /* JADX INFO: renamed from: e */
    public String m32961e() {
        return this.f29575b;
    }

    /* JADX INFO: renamed from: f */
    public void m32962f(String str) {
        this.f29574a = str;
    }

    /* JADX INFO: renamed from: g */
    public void m32963g(Map map) {
        this.f29577d = map;
    }

    /* JADX INFO: renamed from: h */
    public void m32964h(String str) {
        this.f29575b = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29574a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29574a);
        }
        if (this.f29575b != null) {
            interfaceC7484k1.mo32397l("version").mo32388c(this.f29575b);
        }
        if (this.f29576c != null) {
            interfaceC7484k1.mo32397l("raw_description").mo32388c(this.f29576c);
        }
        Map map = this.f29577d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29577d.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7576z(C7576z c7576z) {
        this.f29574a = c7576z.f29574a;
        this.f29575b = c7576z.f29575b;
        this.f29576c = c7576z.f29576c;
        this.f29577d = AbstractC7680c.m33363b(c7576z.f29577d);
    }
}
