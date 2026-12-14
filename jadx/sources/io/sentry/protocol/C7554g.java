package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7554g implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private List f29468a;

    /* JADX INFO: renamed from: b */
    private Map f29469b;

    /* JADX INFO: renamed from: io.sentry.protocol.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7554g mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            List arrayList = null;
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("values")) {
                    arrayList = interfaceC7478j1.mo32316u1(iLogger, new C7553f.a());
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            C7554g c7554g = new C7554g(arrayList);
            c7554g.m32799b(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7554g;
        }
    }

    public C7554g(List list) {
        this.f29468a = list;
    }

    /* JADX INFO: renamed from: a */
    public List m32798a() {
        return this.f29468a;
    }

    /* JADX INFO: renamed from: b */
    public void m32799b(Map map) {
        this.f29469b = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7554g.class != obj.getClass()) {
            return false;
        }
        return AbstractC7706w.m33456a(this.f29468a, ((C7554g) obj).f29468a);
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29468a);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("values").mo32394i(iLogger, this.f29468a);
        Map map = this.f29469b;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29469b.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
