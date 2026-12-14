package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.c4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7360c4 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final C7574x f28959a;

    /* JADX INFO: renamed from: b */
    private final String f28960b;

    /* JADX INFO: renamed from: c */
    private final String f28961c;

    /* JADX INFO: renamed from: d */
    private final String f28962d;

    /* JADX INFO: renamed from: e */
    private final String f28963e;

    /* JADX INFO: renamed from: f */
    private final String f28964f;

    /* JADX INFO: renamed from: i */
    private final String f28965i;

    /* JADX INFO: renamed from: n */
    private final String f28966n;

    /* JADX INFO: renamed from: o */
    private final String f28967o;

    /* JADX INFO: renamed from: p */
    private final C7574x f28968p;

    /* JADX INFO: renamed from: q */
    private Map f28969q;

    /* JADX INFO: renamed from: io.sentry.c4$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        /* JADX INFO: renamed from: c */
        private Exception m31910c(String str, ILogger iLogger) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            iLogger.mo30529b(EnumC7422f3.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7360c4 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) throws Exception {
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            C7574x c7574xMo30240a = null;
            String strMo32300I = null;
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            String strMo32309f3 = null;
            String strMo32309f4 = null;
            String strMo32309f5 = null;
            C7574x c7574xMo30240a2 = null;
            String strMo32309f6 = null;
            while (true) {
                C7574x c7574x = c7574xMo30240a;
                String str = strMo32300I;
                if (interfaceC7478j1.peek() != EnumC7718b.NAME) {
                    if (c7574x == null) {
                        throw m31910c("trace_id", iLogger);
                    }
                    if (str == null) {
                        throw m31910c("public_key", iLogger);
                    }
                    C7360c4 c7360c4 = new C7360c4(c7574x, str, strMo32309f0, strMo32309f1, strMo32309f2, strMo32309f3, strMo32309f4, strMo32309f5, c7574xMo30240a2, strMo32309f6);
                    c7360c4.m31909c(concurrentHashMap);
                    interfaceC7478j1.mo32314q();
                    return c7360c4;
                }
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "replay_id":
                        c7574xMo30240a2 = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "user_id":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "environment":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "sample_rand":
                        strMo32309f6 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "sample_rate":
                        strMo32309f4 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "release":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "trace_id":
                        c7574xMo30240a = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        strMo32300I = str;
                        break;
                    case "sampled":
                        strMo32309f5 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    case "public_key":
                        strMo32300I = interfaceC7478j1.mo32300I();
                        c7574xMo30240a = c7574x;
                        break;
                    case "transaction":
                        strMo32309f3 = interfaceC7478j1.mo32309f0();
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        c7574xMo30240a = c7574x;
                        strMo32300I = str;
                        break;
                }
            }
        }
    }

    C7360c4(C7574x c7574x, String str) {
        this(c7574x, str, null, null, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public String m31907a() {
        return this.f28966n;
    }

    /* JADX INFO: renamed from: b */
    public String m31908b() {
        return this.f28965i;
    }

    /* JADX INFO: renamed from: c */
    public void m31909c(Map map) {
        this.f28969q = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("trace_id").mo32394i(iLogger, this.f28959a);
        interfaceC7484k1.mo32397l("public_key").mo32388c(this.f28960b);
        if (this.f28961c != null) {
            interfaceC7484k1.mo32397l("release").mo32388c(this.f28961c);
        }
        if (this.f28962d != null) {
            interfaceC7484k1.mo32397l("environment").mo32388c(this.f28962d);
        }
        if (this.f28963e != null) {
            interfaceC7484k1.mo32397l("user_id").mo32388c(this.f28963e);
        }
        if (this.f28964f != null) {
            interfaceC7484k1.mo32397l("transaction").mo32388c(this.f28964f);
        }
        if (this.f28965i != null) {
            interfaceC7484k1.mo32397l("sample_rate").mo32388c(this.f28965i);
        }
        if (this.f28966n != null) {
            interfaceC7484k1.mo32397l("sample_rand").mo32388c(this.f28966n);
        }
        if (this.f28967o != null) {
            interfaceC7484k1.mo32397l("sampled").mo32388c(this.f28967o);
        }
        if (this.f28968p != null) {
            interfaceC7484k1.mo32397l("replay_id").mo32394i(iLogger, this.f28968p);
        }
        Map map = this.f28969q;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f28969q.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7360c4(C7574x c7574x, String str, String str2, String str3, String str4, String str5, String str6, String str7, C7574x c7574x2) {
        this(c7574x, str, str2, str3, str4, str5, str6, str7, c7574x2, null);
    }

    C7360c4(C7574x c7574x, String str, String str2, String str3, String str4, String str5, String str6, String str7, C7574x c7574x2, String str8) {
        this.f28959a = c7574x;
        this.f28960b = str;
        this.f28961c = str2;
        this.f28962d = str3;
        this.f28963e = str4;
        this.f28964f = str5;
        this.f28965i = str6;
        this.f28967o = str7;
        this.f28968p = c7574x2;
        this.f28966n = str8;
    }
}
