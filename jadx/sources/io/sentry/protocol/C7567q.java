package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7567q implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29547a;

    /* JADX INFO: renamed from: b */
    private Integer f29548b;

    /* JADX INFO: renamed from: c */
    private Integer f29549c;

    /* JADX INFO: renamed from: d */
    private Integer f29550d;

    /* JADX INFO: renamed from: e */
    private Map f29551e;

    /* JADX INFO: renamed from: io.sentry.protocol.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7567q mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7567q c7567q = new C7567q();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "sdk_name":
                        c7567q.f29547a = interfaceC7478j1.mo32309f0();
                        break;
                    case "version_patchlevel":
                        c7567q.f29550d = interfaceC7478j1.mo32304Q();
                        break;
                    case "version_major":
                        c7567q.f29548b = interfaceC7478j1.mo32304Q();
                        break;
                    case "version_minor":
                        c7567q.f29549c = interfaceC7478j1.mo32304Q();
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
            c7567q.m32914e(map);
            return c7567q;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32914e(Map map) {
        this.f29551e = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29547a != null) {
            interfaceC7484k1.mo32397l("sdk_name").mo32388c(this.f29547a);
        }
        if (this.f29548b != null) {
            interfaceC7484k1.mo32397l("version_major").mo32393h(this.f29548b);
        }
        if (this.f29549c != null) {
            interfaceC7484k1.mo32397l("version_minor").mo32393h(this.f29549c);
        }
        if (this.f29550d != null) {
            interfaceC7484k1.mo32397l("version_patchlevel").mo32393h(this.f29550d);
        }
        Map map = this.f29551e;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29551e.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
