package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: io.sentry.protocol.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7575y implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29571a;

    /* JADX INFO: renamed from: b */
    private String f29572b;

    /* JADX INFO: renamed from: c */
    private Map f29573c;

    /* JADX INFO: renamed from: io.sentry.protocol.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7575y mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32300I = null;
            String strMo32300I2 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    strMo32300I = interfaceC7478j1.mo32300I();
                } else if (strMo32320z0.equals("version")) {
                    strMo32300I2 = interfaceC7478j1.mo32300I();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            if (strMo32300I == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo32300I2 != null) {
                C7575y c7575y = new C7575y(strMo32300I, strMo32300I2);
                c7575y.m32955c(map);
                return c7575y;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    public C7575y(String str, String str2) {
        this.f29571a = (String) AbstractC7706w.m33458c(str, "name is required.");
        this.f29572b = (String) AbstractC7706w.m33458c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: a */
    public String m32953a() {
        return this.f29571a;
    }

    /* JADX INFO: renamed from: b */
    public String m32954b() {
        return this.f29572b;
    }

    /* JADX INFO: renamed from: c */
    public void m32955c(Map map) {
        this.f29573c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7575y.class == obj.getClass()) {
            C7575y c7575y = (C7575y) obj;
            if (Objects.equals(this.f29571a, c7575y.f29571a) && Objects.equals(this.f29572b, c7575y.f29572b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f29571a, this.f29572b);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29571a);
        interfaceC7484k1.mo32397l("version").mo32388c(this.f29572b);
        Map map = this.f29573c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29573c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
