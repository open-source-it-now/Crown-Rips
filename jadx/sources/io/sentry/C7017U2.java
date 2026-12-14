package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.U2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7017U2 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final String f27757a;

    /* JADX INFO: renamed from: b */
    private final Integer f27758b;

    /* JADX INFO: renamed from: c */
    private final String f27759c;

    /* JADX INFO: renamed from: d */
    private final String f27760d;

    /* JADX INFO: renamed from: e */
    private final EnumC7414e3 f27761e;

    /* JADX INFO: renamed from: f */
    private final int f27762f;

    /* JADX INFO: renamed from: i */
    private final Callable f27763i;

    /* JADX INFO: renamed from: n */
    private final String f27764n;

    /* JADX INFO: renamed from: o */
    private Map f27765o;

    /* JADX INFO: renamed from: io.sentry.U2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m30739c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7017U2 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            EnumC7414e3 enumC7414e3 = null;
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            String strMo32309f3 = null;
            Integer numMo32304Q = null;
            int iNextInt = 0;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "item_count":
                        numMo32304Q = interfaceC7478j1.mo32304Q();
                        break;
                    case "length":
                        iNextInt = interfaceC7478j1.nextInt();
                        break;
                    case "filename":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    case "attachment_type":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        enumC7414e3 = (EnumC7414e3) interfaceC7478j1.mo32308d1(iLogger, new EnumC7414e3.a());
                        break;
                    case "content_type":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "platform":
                        strMo32309f3 = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                        break;
                }
            }
            if (enumC7414e3 == null) {
                throw m30739c("type", iLogger);
            }
            C7017U2 c7017u2 = new C7017U2(enumC7414e3, iNextInt, strMo32309f0, strMo32309f1, strMo32309f2, strMo32309f3, numMo32304Q);
            c7017u2.m30738c(map);
            interfaceC7478j1.mo32314q();
            return c7017u2;
        }
    }

    public C7017U2(EnumC7414e3 enumC7414e3, int i10, String str, String str2, String str3, String str4, Integer num) {
        this.f27761e = (EnumC7414e3) AbstractC7706w.m33458c(enumC7414e3, "type is required");
        this.f27757a = str;
        this.f27762f = i10;
        this.f27759c = str2;
        this.f27763i = null;
        this.f27764n = str3;
        this.f27760d = str4;
        this.f27758b = num;
    }

    /* JADX INFO: renamed from: a */
    public int m30736a() {
        Callable callable = this.f27763i;
        if (callable == null) {
            return this.f27762f;
        }
        try {
            return ((Integer) callable.call()).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public EnumC7414e3 m30737b() {
        return this.f27761e;
    }

    /* JADX INFO: renamed from: c */
    public void m30738c(Map map) {
        this.f27765o = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f27757a != null) {
            interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.CONTENT_TYPE).mo32388c(this.f27757a);
        }
        if (this.f27759c != null) {
            interfaceC7484k1.mo32397l("filename").mo32388c(this.f27759c);
        }
        interfaceC7484k1.mo32397l("type").mo32394i(iLogger, this.f27761e);
        if (this.f27764n != null) {
            interfaceC7484k1.mo32397l("attachment_type").mo32388c(this.f27764n);
        }
        if (this.f27760d != null) {
            interfaceC7484k1.mo32397l("platform").mo32388c(this.f27760d);
        }
        if (this.f27758b != null) {
            interfaceC7484k1.mo32397l("item_count").mo32393h(this.f27758b);
        }
        interfaceC7484k1.mo32397l("length").mo32386a(m30736a());
        Map map = this.f27765o;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f27765o.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7017U2(EnumC7414e3 enumC7414e3, Callable callable, String str, String str2, String str3) {
        this(enumC7414e3, callable, str, str2, str3, (String) null, (Integer) null);
    }

    C7017U2(EnumC7414e3 enumC7414e3, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        this.f27761e = (EnumC7414e3) AbstractC7706w.m33458c(enumC7414e3, "type is required");
        this.f27757a = str;
        this.f27762f = -1;
        this.f27759c = str2;
        this.f27763i = callable;
        this.f27764n = str3;
        this.f27760d = str4;
        this.f27758b = num;
    }

    C7017U2(EnumC7414e3 enumC7414e3, Callable callable, String str, String str2) {
        this(enumC7414e3, callable, str, str2, null);
    }
}
