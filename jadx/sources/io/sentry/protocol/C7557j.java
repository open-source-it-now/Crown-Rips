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

/* JADX INFO: renamed from: io.sentry.protocol.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7557j implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29481a;

    /* JADX INFO: renamed from: b */
    private Integer f29482b;

    /* JADX INFO: renamed from: c */
    private String f29483c;

    /* JADX INFO: renamed from: d */
    private String f29484d;

    /* JADX INFO: renamed from: e */
    private Integer f29485e;

    /* JADX INFO: renamed from: f */
    private String f29486f;

    /* JADX INFO: renamed from: i */
    private Boolean f29487i;

    /* JADX INFO: renamed from: n */
    private String f29488n;

    /* JADX INFO: renamed from: o */
    private String f29489o;

    /* JADX INFO: renamed from: p */
    private Map f29490p;

    /* JADX INFO: renamed from: io.sentry.protocol.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7557j mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7557j c7557j = new C7557j();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "npot_support":
                        c7557j.f29489o = interfaceC7478j1.mo32309f0();
                        break;
                    case "vendor_id":
                        c7557j.f29483c = interfaceC7478j1.mo32309f0();
                        break;
                    case "multi_threaded_rendering":
                        c7557j.f29487i = interfaceC7478j1.mo32302M0();
                        break;
                    case "id":
                        c7557j.f29482b = interfaceC7478j1.mo32304Q();
                        break;
                    case "name":
                        c7557j.f29481a = interfaceC7478j1.mo32309f0();
                        break;
                    case "vendor_name":
                        c7557j.f29484d = interfaceC7478j1.mo32309f0();
                        break;
                    case "version":
                        c7557j.f29488n = interfaceC7478j1.mo32309f0();
                        break;
                    case "api_type":
                        c7557j.f29486f = interfaceC7478j1.mo32309f0();
                        break;
                    case "memory_size":
                        c7557j.f29485e = interfaceC7478j1.mo32304Q();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7557j.m32826j(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7557j;
        }
    }

    public C7557j() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7557j.class == obj.getClass()) {
            C7557j c7557j = (C7557j) obj;
            if (AbstractC7706w.m33456a(this.f29481a, c7557j.f29481a) && AbstractC7706w.m33456a(this.f29482b, c7557j.f29482b) && AbstractC7706w.m33456a(this.f29483c, c7557j.f29483c) && AbstractC7706w.m33456a(this.f29484d, c7557j.f29484d) && AbstractC7706w.m33456a(this.f29485e, c7557j.f29485e) && AbstractC7706w.m33456a(this.f29486f, c7557j.f29486f) && AbstractC7706w.m33456a(this.f29487i, c7557j.f29487i) && AbstractC7706w.m33456a(this.f29488n, c7557j.f29488n) && AbstractC7706w.m33456a(this.f29489o, c7557j.f29489o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29481a, this.f29482b, this.f29483c, this.f29484d, this.f29485e, this.f29486f, this.f29487i, this.f29488n, this.f29489o);
    }

    /* JADX INFO: renamed from: j */
    public void m32826j(Map map) {
        this.f29490p = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29481a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29481a);
        }
        if (this.f29482b != null) {
            interfaceC7484k1.mo32397l("id").mo32393h(this.f29482b);
        }
        if (this.f29483c != null) {
            interfaceC7484k1.mo32397l("vendor_id").mo32388c(this.f29483c);
        }
        if (this.f29484d != null) {
            interfaceC7484k1.mo32397l("vendor_name").mo32388c(this.f29484d);
        }
        if (this.f29485e != null) {
            interfaceC7484k1.mo32397l("memory_size").mo32393h(this.f29485e);
        }
        if (this.f29486f != null) {
            interfaceC7484k1.mo32397l("api_type").mo32388c(this.f29486f);
        }
        if (this.f29487i != null) {
            interfaceC7484k1.mo32397l("multi_threaded_rendering").mo32395j(this.f29487i);
        }
        if (this.f29488n != null) {
            interfaceC7484k1.mo32397l("version").mo32388c(this.f29488n);
        }
        if (this.f29489o != null) {
            interfaceC7484k1.mo32397l("npot_support").mo32388c(this.f29489o);
        }
        Map map = this.f29490p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29490p.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7557j(C7557j c7557j) {
        this.f29481a = c7557j.f29481a;
        this.f29482b = c7557j.f29482b;
        this.f29483c = c7557j.f29483c;
        this.f29484d = c7557j.f29484d;
        this.f29485e = c7557j.f29485e;
        this.f29486f = c7557j.f29486f;
        this.f29487i = c7557j.f29487i;
        this.f29488n = c7557j.f29488n;
        this.f29489o = c7557j.f29489o;
        this.f29490p = AbstractC7680c.m33363b(c7557j.f29490p);
    }
}
