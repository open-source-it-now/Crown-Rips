package io.sentry.protocol;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* JADX INFO: renamed from: io.sentry.protocol.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7562o implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29517a;

    /* JADX INFO: renamed from: b */
    private String f29518b;

    /* JADX INFO: renamed from: c */
    private String f29519c;

    /* JADX INFO: renamed from: d */
    private Object f29520d;

    /* JADX INFO: renamed from: e */
    private String f29521e;

    /* JADX INFO: renamed from: f */
    private Map f29522f;

    /* JADX INFO: renamed from: i */
    private Map f29523i;

    /* JADX INFO: renamed from: n */
    private Long f29524n;

    /* JADX INFO: renamed from: o */
    private Map f29525o;

    /* JADX INFO: renamed from: p */
    private String f29526p;

    /* JADX INFO: renamed from: q */
    private String f29527q;

    /* JADX INFO: renamed from: r */
    private Map f29528r;

    /* JADX INFO: renamed from: io.sentry.protocol.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7562o mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7562o c7562o = new C7562o();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "fragment":
                        c7562o.f29526p = interfaceC7478j1.mo32309f0();
                        break;
                    case "method":
                        c7562o.f29518b = interfaceC7478j1.mo32309f0();
                        break;
                    case "env":
                        Map map = (Map) interfaceC7478j1.mo32312n1();
                        if (map == null) {
                            break;
                        } else {
                            c7562o.f29523i = AbstractC7680c.m33363b(map);
                            break;
                        }
                        break;
                    case "url":
                        c7562o.f29517a = interfaceC7478j1.mo32309f0();
                        break;
                    case "data":
                        c7562o.f29520d = interfaceC7478j1.mo32312n1();
                        break;
                    case "other":
                        Map map2 = (Map) interfaceC7478j1.mo32312n1();
                        if (map2 == null) {
                            break;
                        } else {
                            c7562o.f29525o = AbstractC7680c.m33363b(map2);
                            break;
                        }
                        break;
                    case "headers":
                        Map map3 = (Map) interfaceC7478j1.mo32312n1();
                        if (map3 == null) {
                            break;
                        } else {
                            c7562o.f29522f = AbstractC7680c.m33363b(map3);
                            break;
                        }
                        break;
                    case "cookies":
                        c7562o.f29521e = interfaceC7478j1.mo32309f0();
                        break;
                    case "body_size":
                        c7562o.f29524n = interfaceC7478j1.mo32305V();
                        break;
                    case "query_string":
                        c7562o.f29519c = interfaceC7478j1.mo32309f0();
                        break;
                    case "api_target":
                        c7562o.f29527q = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7562o.m32884m(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7562o;
        }
    }

    public C7562o() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7562o.class == obj.getClass()) {
            C7562o c7562o = (C7562o) obj;
            if (AbstractC7706w.m33456a(this.f29517a, c7562o.f29517a) && AbstractC7706w.m33456a(this.f29518b, c7562o.f29518b) && AbstractC7706w.m33456a(this.f29519c, c7562o.f29519c) && AbstractC7706w.m33456a(this.f29521e, c7562o.f29521e) && AbstractC7706w.m33456a(this.f29522f, c7562o.f29522f) && AbstractC7706w.m33456a(this.f29523i, c7562o.f29523i) && AbstractC7706w.m33456a(this.f29524n, c7562o.f29524n) && AbstractC7706w.m33456a(this.f29526p, c7562o.f29526p) && AbstractC7706w.m33456a(this.f29527q, c7562o.f29527q)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29517a, this.f29518b, this.f29519c, this.f29521e, this.f29522f, this.f29523i, this.f29524n, this.f29526p, this.f29527q);
    }

    /* JADX INFO: renamed from: l */
    public Map m32883l() {
        return this.f29522f;
    }

    /* JADX INFO: renamed from: m */
    public void m32884m(Map map) {
        this.f29528r = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29517a != null) {
            interfaceC7484k1.mo32397l(ImagesContract.URL).mo32388c(this.f29517a);
        }
        if (this.f29518b != null) {
            interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.METHOD).mo32388c(this.f29518b);
        }
        if (this.f29519c != null) {
            interfaceC7484k1.mo32397l("query_string").mo32388c(this.f29519c);
        }
        if (this.f29520d != null) {
            interfaceC7484k1.mo32397l(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).mo32394i(iLogger, this.f29520d);
        }
        if (this.f29521e != null) {
            interfaceC7484k1.mo32397l("cookies").mo32388c(this.f29521e);
        }
        if (this.f29522f != null) {
            interfaceC7484k1.mo32397l("headers").mo32394i(iLogger, this.f29522f);
        }
        if (this.f29523i != null) {
            interfaceC7484k1.mo32397l("env").mo32394i(iLogger, this.f29523i);
        }
        if (this.f29525o != null) {
            interfaceC7484k1.mo32397l("other").mo32394i(iLogger, this.f29525o);
        }
        if (this.f29526p != null) {
            interfaceC7484k1.mo32397l("fragment").mo32394i(iLogger, this.f29526p);
        }
        if (this.f29524n != null) {
            interfaceC7484k1.mo32397l("body_size").mo32394i(iLogger, this.f29524n);
        }
        if (this.f29527q != null) {
            interfaceC7484k1.mo32397l("api_target").mo32394i(iLogger, this.f29527q);
        }
        Map map = this.f29528r;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29528r.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7562o(C7562o c7562o) {
        this.f29517a = c7562o.f29517a;
        this.f29521e = c7562o.f29521e;
        this.f29518b = c7562o.f29518b;
        this.f29519c = c7562o.f29519c;
        this.f29522f = AbstractC7680c.m33363b(c7562o.f29522f);
        this.f29523i = AbstractC7680c.m33363b(c7562o.f29523i);
        this.f29525o = AbstractC7680c.m33363b(c7562o.f29525o);
        this.f29528r = AbstractC7680c.m33363b(c7562o.f29528r);
        this.f29520d = c7562o.f29520d;
        this.f29526p = c7562o.f29526p;
        this.f29524n = c7562o.f29524n;
        this.f29527q = c7562o.f29527q;
    }
}
