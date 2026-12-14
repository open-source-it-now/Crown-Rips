package io.sentry.protocol;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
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

/* JADX INFO: renamed from: io.sentry.protocol.I */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7545I implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29385a;

    /* JADX INFO: renamed from: b */
    private String f29386b;

    /* JADX INFO: renamed from: c */
    private String f29387c;

    /* JADX INFO: renamed from: d */
    private String f29388d;

    /* JADX INFO: renamed from: e */
    private String f29389e;

    /* JADX INFO: renamed from: f */
    private C7556i f29390f;

    /* JADX INFO: renamed from: i */
    private Map f29391i;

    /* JADX INFO: renamed from: n */
    private Map f29392n;

    /* JADX INFO: renamed from: io.sentry.protocol.I$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7545I mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7545I c7545i = new C7545I();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "username":
                        c7545i.f29387c = interfaceC7478j1.mo32309f0();
                        break;
                    case "id":
                        c7545i.f29386b = interfaceC7478j1.mo32309f0();
                        break;
                    case "geo":
                        c7545i.f29390f = new C7556i.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    case "data":
                        c7545i.f29391i = AbstractC7680c.m33363b((Map) interfaceC7478j1.mo32312n1());
                        break;
                    case "name":
                        c7545i.f29389e = interfaceC7478j1.mo32309f0();
                        break;
                    case "email":
                        c7545i.f29385a = interfaceC7478j1.mo32309f0();
                        break;
                    case "ip_address":
                        c7545i.f29388d = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7545i.m32655q(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7545i;
        }
    }

    public C7545I() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7545I.class == obj.getClass()) {
            C7545I c7545i = (C7545I) obj;
            if (AbstractC7706w.m33456a(this.f29385a, c7545i.f29385a) && AbstractC7706w.m33456a(this.f29386b, c7545i.f29386b) && AbstractC7706w.m33456a(this.f29387c, c7545i.f29387c) && AbstractC7706w.m33456a(this.f29388d, c7545i.f29388d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public String m32646h() {
        return this.f29385a;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29385a, this.f29386b, this.f29387c, this.f29388d);
    }

    /* JADX INFO: renamed from: i */
    public String m32647i() {
        return this.f29386b;
    }

    /* JADX INFO: renamed from: j */
    public String m32648j() {
        return this.f29388d;
    }

    /* JADX INFO: renamed from: k */
    public String m32649k() {
        return this.f29387c;
    }

    /* JADX INFO: renamed from: l */
    public void m32650l(Map map) {
        this.f29391i = AbstractC7680c.m33363b(map);
    }

    /* JADX INFO: renamed from: m */
    public void m32651m(String str) {
        this.f29385a = str;
    }

    /* JADX INFO: renamed from: n */
    public void m32652n(C7556i c7556i) {
        this.f29390f = c7556i;
    }

    /* JADX INFO: renamed from: o */
    public void m32653o(String str) {
        this.f29386b = str;
    }

    /* JADX INFO: renamed from: p */
    public void m32654p(String str) {
        this.f29388d = str;
    }

    /* JADX INFO: renamed from: q */
    public void m32655q(Map map) {
        this.f29392n = map;
    }

    /* JADX INFO: renamed from: r */
    public void m32656r(String str) {
        this.f29387c = str;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29385a != null) {
            interfaceC7484k1.mo32397l(Scopes.EMAIL).mo32388c(this.f29385a);
        }
        if (this.f29386b != null) {
            interfaceC7484k1.mo32397l("id").mo32388c(this.f29386b);
        }
        if (this.f29387c != null) {
            interfaceC7484k1.mo32397l("username").mo32388c(this.f29387c);
        }
        if (this.f29388d != null) {
            interfaceC7484k1.mo32397l("ip_address").mo32388c(this.f29388d);
        }
        if (this.f29389e != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29389e);
        }
        if (this.f29390f != null) {
            interfaceC7484k1.mo32397l("geo");
            this.f29390f.serialize(interfaceC7484k1, iLogger);
        }
        if (this.f29391i != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29391i);
        }
        Map map = this.f29392n;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29392n.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7545I(C7545I c7545i) {
        this.f29385a = c7545i.f29385a;
        this.f29387c = c7545i.f29387c;
        this.f29386b = c7545i.f29386b;
        this.f29388d = c7545i.f29388d;
        this.f29389e = c7545i.f29389e;
        this.f29390f = c7545i.f29390f;
        this.f29391i = AbstractC7680c.m33363b(c7545i.f29391i);
        this.f29392n = AbstractC7680c.m33363b(c7545i.f29392n);
    }
}
