package io.sentry.profilemeasurements;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.profilemeasurements.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7531a implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private Map f29314a;

    /* JADX INFO: renamed from: b */
    private String f29315b;

    /* JADX INFO: renamed from: c */
    private Collection f29316c;

    /* JADX INFO: renamed from: io.sentry.profilemeasurements.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7531a mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7531a c7531a = new C7531a();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("values")) {
                    List listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7532b.a());
                    if (listMo32316u1 != null) {
                        c7531a.f29316c = listMo32316u1;
                    }
                } else if (strMo32320z0.equals("unit")) {
                    String strMo32309f0 = interfaceC7478j1.mo32309f0();
                    if (strMo32309f0 != null) {
                        c7531a.f29315b = strMo32309f0;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7531a.m32522c(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7531a;
        }
    }

    public C7531a() {
        this("unknown", new ArrayList());
    }

    /* JADX INFO: renamed from: c */
    public void m32522c(Map map) {
        this.f29314a = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7531a.class == obj.getClass()) {
            C7531a c7531a = (C7531a) obj;
            if (AbstractC7706w.m33456a(this.f29314a, c7531a.f29314a) && this.f29315b.equals(c7531a.f29315b) && new ArrayList(this.f29316c).equals(new ArrayList(c7531a.f29316c))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29314a, this.f29315b, this.f29316c);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("unit").mo32394i(iLogger, this.f29315b);
        interfaceC7484k1.mo32397l("values").mo32394i(iLogger, this.f29316c);
        Map map = this.f29314a;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29314a.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7531a(String str, Collection collection) {
        this.f29315b = str;
        this.f29316c = collection;
    }
}
