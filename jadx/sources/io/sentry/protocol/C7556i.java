package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7556i implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29477a;

    /* JADX INFO: renamed from: b */
    private String f29478b;

    /* JADX INFO: renamed from: c */
    private String f29479c;

    /* JADX INFO: renamed from: d */
    private Map f29480d;

    /* JADX INFO: renamed from: io.sentry.protocol.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7556i mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7556i c7556i = new C7556i();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "region":
                        c7556i.f29479c = interfaceC7478j1.mo32309f0();
                        break;
                    case "city":
                        c7556i.f29477a = interfaceC7478j1.mo32309f0();
                        break;
                    case "country_code":
                        c7556i.f29478b = interfaceC7478j1.mo32309f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7556i.m32815g(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7556i;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m32812d(String str) {
        this.f29477a = str;
    }

    /* JADX INFO: renamed from: e */
    public void m32813e(String str) {
        this.f29478b = str;
    }

    /* JADX INFO: renamed from: f */
    public void m32814f(String str) {
        this.f29479c = str;
    }

    /* JADX INFO: renamed from: g */
    public void m32815g(Map map) {
        this.f29480d = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29477a != null) {
            interfaceC7484k1.mo32397l("city").mo32388c(this.f29477a);
        }
        if (this.f29478b != null) {
            interfaceC7484k1.mo32397l("country_code").mo32388c(this.f29478b);
        }
        if (this.f29479c != null) {
            interfaceC7484k1.mo32397l("region").mo32388c(this.f29479c);
        }
        Map map = this.f29480d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29480d.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
