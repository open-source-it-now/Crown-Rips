package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7549b implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29422a;

    /* JADX INFO: renamed from: b */
    private String f29423b;

    /* JADX INFO: renamed from: c */
    private Map f29424c;

    /* JADX INFO: renamed from: io.sentry.protocol.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7549b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7549b c7549b = new C7549b();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    c7549b.f29422a = interfaceC7478j1.mo32309f0();
                } else if (strMo32320z0.equals("version")) {
                    c7549b.f29423b = interfaceC7478j1.mo32309f0();
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                }
            }
            c7549b.m32709c(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7549b;
        }
    }

    public C7549b() {
    }

    /* JADX INFO: renamed from: c */
    public void m32709c(Map map) {
        this.f29424c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7549b.class == obj.getClass()) {
            C7549b c7549b = (C7549b) obj;
            if (AbstractC7706w.m33456a(this.f29422a, c7549b.f29422a) && AbstractC7706w.m33456a(this.f29423b, c7549b.f29423b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29422a, this.f29423b);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29422a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29422a);
        }
        if (this.f29423b != null) {
            interfaceC7484k1.mo32397l("version").mo32388c(this.f29423b);
        }
        Map map = this.f29424c;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29424c.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    C7549b(C7549b c7549b) {
        this.f29422a = c7549b.f29422a;
        this.f29423b = c7549b.f29423b;
        this.f29424c = AbstractC7680c.m33363b(c7549b.f29424c);
    }
}
