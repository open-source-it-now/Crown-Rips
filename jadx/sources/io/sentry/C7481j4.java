package io.sentry;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.C7574x;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.j4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7481j4 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private final C7574x f29224a;

    /* JADX INFO: renamed from: b */
    private String f29225b;

    /* JADX INFO: renamed from: c */
    private String f29226c;

    /* JADX INFO: renamed from: d */
    private String f29227d;

    /* JADX INFO: renamed from: e */
    private Map f29228e;

    /* JADX INFO: renamed from: io.sentry.j4$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7481j4 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7574x c7574xMo30240a = null;
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "comments":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        break;
                    case "name":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
                        break;
                    case "email":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    case "event_id":
                        c7574xMo30240a = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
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
            if (c7574xMo30240a != null) {
                C7481j4 c7481j4 = new C7481j4(c7574xMo30240a, strMo32309f0, strMo32309f1, strMo32309f2);
                c7481j4.m32384a(map);
                return c7481j4;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
            iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"event_id\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public C7481j4(C7574x c7574x, String str, String str2, String str3) {
        this.f29224a = c7574x;
        this.f29225b = str;
        this.f29226c = str2;
        this.f29227d = str3;
    }

    /* JADX INFO: renamed from: a */
    public void m32384a(Map map) {
        this.f29228e = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("event_id");
        this.f29224a.serialize(interfaceC7484k1, iLogger);
        if (this.f29225b != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29225b);
        }
        if (this.f29226c != null) {
            interfaceC7484k1.mo32397l(Scopes.EMAIL).mo32388c(this.f29226c);
        }
        if (this.f29227d != null) {
            interfaceC7484k1.mo32397l("comments").mo32388c(this.f29227d);
        }
        Map map = this.f29228e;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29228e.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public String toString() {
        return "UserFeedback{eventId=" + this.f29224a + ", name='" + this.f29225b + "', email='" + this.f29226c + "', comments='" + this.f29227d + "'}";
    }
}
