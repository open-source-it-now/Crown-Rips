package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7542F implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String[] f29381a;

    /* JADX INFO: renamed from: b */
    private Map f29382b;

    /* JADX INFO: renamed from: io.sentry.protocol.F$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7542F mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7542F c7542f = new C7542F();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("active_profiles")) {
                    List list = (List) interfaceC7478j1.mo32312n1();
                    if (list != null) {
                        String[] strArr = new String[list.size()];
                        list.toArray(strArr);
                        c7542f.f29381a = strArr;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7542f.m32635b(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7542f;
        }
    }

    public C7542F() {
    }

    /* JADX INFO: renamed from: b */
    public void m32635b(Map map) {
        this.f29382b = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7542F.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f29381a, ((C7542F) obj).f29381a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f29381a);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29381a != null) {
            interfaceC7484k1.mo32397l("active_profiles").mo32394i(iLogger, this.f29381a);
        }
        Map map = this.f29382b;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29382b.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7542F(C7542F c7542f) {
        this.f29381a = c7542f.f29381a;
        this.f29382b = AbstractC7680c.m33363b(c7542f.f29382b);
    }
}
