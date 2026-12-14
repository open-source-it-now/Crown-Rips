package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7546J implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final String f29393a;

    /* JADX INFO: renamed from: b */
    private final List f29394b;

    /* JADX INFO: renamed from: c */
    private Map f29395c;

    /* JADX INFO: renamed from: io.sentry.protocol.J$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7546J mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            List listMo32316u1 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("rendering_system")) {
                    strMo32309f0 = interfaceC7478j1.mo32309f0();
                } else if (strMo32320z0.equals("windows")) {
                    listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7547K.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            C7546J c7546j = new C7546J(strMo32309f0, listMo32316u1);
            c7546j.m32658a(map);
            return c7546j;
        }
    }

    public C7546J(String str, List list) {
        this.f29393a = str;
        this.f29394b = list;
    }

    /* JADX INFO: renamed from: a */
    public void m32658a(Map map) {
        this.f29395c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29393a != null) {
            interfaceC7484k1.mo32397l("rendering_system").mo32388c(this.f29393a);
        }
        if (this.f29394b != null) {
            interfaceC7484k1.mo32397l("windows").mo32394i(iLogger, this.f29394b);
        }
        Map map = this.f29395c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29395c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
