package io.sentry.clientreport;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.clientreport.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7391g implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final String f29043a;

    /* JADX INFO: renamed from: b */
    private final String f29044b;

    /* JADX INFO: renamed from: c */
    private final Long f29045c;

    /* JADX INFO: renamed from: d */
    private Map f29046d;

    /* JADX INFO: renamed from: io.sentry.clientreport.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m32032c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7391g mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            Long lMo32305V = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "quantity":
                        lMo32305V = interfaceC7478j1.mo32305V();
                        break;
                    case "reason":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "category":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            interfaceC7478j1.mo32314q();
            if (strMo32309f0 == null) {
                throw m32032c("reason", iLogger);
            }
            if (strMo32309f1 == null) {
                throw m32032c("category", iLogger);
            }
            if (lMo32305V == null) {
                throw m32032c(FirebaseAnalytics.Param.QUANTITY, iLogger);
            }
            C7391g c7391g = new C7391g(strMo32309f0, strMo32309f1, lMo32305V);
            c7391g.m32031d(map);
            return c7391g;
        }
    }

    public C7391g(String str, String str2, Long l10) {
        this.f29043a = str;
        this.f29044b = str2;
        this.f29045c = l10;
    }

    /* JADX INFO: renamed from: a */
    public String m32028a() {
        return this.f29044b;
    }

    /* JADX INFO: renamed from: b */
    public Long m32029b() {
        return this.f29045c;
    }

    /* JADX INFO: renamed from: c */
    public String m32030c() {
        return this.f29043a;
    }

    /* JADX INFO: renamed from: d */
    public void m32031d(Map map) {
        this.f29046d = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("reason").mo32388c(this.f29043a);
        interfaceC7484k1.mo32397l("category").mo32388c(this.f29044b);
        interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.QUANTITY).mo32393h(this.f29045c);
        Map map = this.f29046d;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29046d.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public String toString() {
        return "DiscardedEvent{reason='" + this.f29043a + "', category='" + this.f29044b + "', quantity=" + this.f29045c + '}';
    }
}
