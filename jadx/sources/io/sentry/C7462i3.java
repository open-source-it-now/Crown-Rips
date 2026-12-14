package io.sentry;

import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.i3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7462i3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29176a;

    /* JADX INFO: renamed from: b */
    private Object f29177b;

    /* JADX INFO: renamed from: c */
    private Map f29178c;

    /* JADX INFO: renamed from: io.sentry.i3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7462i3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            Object objMo32312n1 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("type")) {
                    strMo32309f0 = interfaceC7478j1.mo32309f0();
                } else if (strMo32320z0.equals("value")) {
                    objMo32312n1 = interfaceC7478j1.mo32312n1();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            if (strMo32309f0 != null) {
                C7462i3 c7462i3 = new C7462i3(strMo32309f0, objMo32312n1);
                c7462i3.m32275a(map);
                return c7462i3;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
            iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"type\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public C7462i3(String str, Object obj) {
        this.f29176a = str;
        if (obj == null || !str.equals("string")) {
            this.f29177b = obj;
        } else {
            this.f29177b = obj.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32275a(Map map) {
        this.f29178c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("type").mo32394i(iLogger, this.f29176a);
        interfaceC7484k1.mo32397l("value").mo32394i(iLogger, this.f29177b);
        Map map = this.f29178c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29178c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
