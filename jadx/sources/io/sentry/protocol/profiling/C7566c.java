package io.sentry.protocol.profiling;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.profiling.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7566c implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29544a;

    /* JADX INFO: renamed from: b */
    private int f29545b;

    /* JADX INFO: renamed from: c */
    private Map f29546c;

    /* JADX INFO: renamed from: io.sentry.protocol.profiling.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7566c mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7566c c7566c = new C7566c();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("priority")) {
                    c7566c.f29545b = interfaceC7478j1.nextInt();
                } else if (strMo32320z0.equals(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    c7566c.f29544a = interfaceC7478j1.mo32309f0();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            c7566c.m32908c(map);
            interfaceC7478j1.mo32314q();
            return c7566c;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32908c(Map map) {
        this.f29546c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29544a != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32394i(iLogger, this.f29544a);
        }
        interfaceC7484k1.mo32397l("priority").mo32394i(iLogger, Integer.valueOf(this.f29545b));
        Map map = this.f29546c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29546c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
