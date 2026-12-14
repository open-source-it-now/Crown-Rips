package io.sentry.protocol;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7555h implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29470a;

    /* JADX INFO: renamed from: b */
    private String f29471b;

    /* JADX INFO: renamed from: c */
    private String f29472c;

    /* JADX INFO: renamed from: d */
    private C7574x f29473d;

    /* JADX INFO: renamed from: e */
    private C7574x f29474e;

    /* JADX INFO: renamed from: f */
    private String f29475f;

    /* JADX INFO: renamed from: i */
    private Map f29476i;

    /* JADX INFO: renamed from: io.sentry.protocol.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7555h mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            String strMo32309f0 = null;
            String strMo32309f1 = null;
            String strMo32309f2 = null;
            C7574x c7574xMo30240a = null;
            C7574x c7574xMo30240a2 = null;
            String strMo32309f3 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "associated_event_id":
                        c7574xMo30240a = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    case "replay_id":
                        c7574xMo30240a2 = new C7574x.a().mo30240a(interfaceC7478j1, iLogger);
                        break;
                    case "url":
                        strMo32309f3 = interfaceC7478j1.mo32309f0();
                        break;
                    case "name":
                        strMo32309f2 = interfaceC7478j1.mo32309f0();
                        break;
                    case "contact_email":
                        strMo32309f1 = interfaceC7478j1.mo32309f0();
                        break;
                    case "message":
                        strMo32309f0 = interfaceC7478j1.mo32309f0();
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
            if (strMo32309f0 == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"message\"", illegalStateException);
                throw illegalStateException;
            }
            C7555h c7555h = new C7555h(strMo32309f0);
            c7555h.f29471b = strMo32309f1;
            c7555h.f29472c = strMo32309f2;
            c7555h.f29473d = c7574xMo30240a;
            c7555h.f29474e = c7574xMo30240a2;
            c7555h.f29475f = strMo32309f3;
            c7555h.f29476i = map;
            return c7555h;
        }
    }

    public C7555h(String str) {
        m32807g(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7555h)) {
            return false;
        }
        C7555h c7555h = (C7555h) obj;
        return AbstractC7706w.m33456a(this.f29470a, c7555h.f29470a) && AbstractC7706w.m33456a(this.f29471b, c7555h.f29471b) && AbstractC7706w.m33456a(this.f29472c, c7555h.f29472c) && AbstractC7706w.m33456a(this.f29473d, c7555h.f29473d) && AbstractC7706w.m33456a(this.f29474e, c7555h.f29474e) && AbstractC7706w.m33456a(this.f29475f, c7555h.f29475f) && AbstractC7706w.m33456a(this.f29476i, c7555h.f29476i);
    }

    /* JADX INFO: renamed from: g */
    public void m32807g(String str) {
        if (str.length() > 4096) {
            this.f29470a = str.substring(0, 4096);
        } else {
            this.f29470a = str;
        }
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29470a, this.f29471b, this.f29472c, this.f29473d, this.f29474e, this.f29475f, this.f29476i);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("message").mo32388c(this.f29470a);
        if (this.f29471b != null) {
            interfaceC7484k1.mo32397l("contact_email").mo32388c(this.f29471b);
        }
        if (this.f29472c != null) {
            interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29472c);
        }
        if (this.f29473d != null) {
            interfaceC7484k1.mo32397l("associated_event_id");
            this.f29473d.serialize(interfaceC7484k1, iLogger);
        }
        if (this.f29474e != null) {
            interfaceC7484k1.mo32397l("replay_id");
            this.f29474e.serialize(interfaceC7484k1, iLogger);
        }
        if (this.f29475f != null) {
            interfaceC7484k1.mo32397l(ImagesContract.URL).mo32388c(this.f29475f);
        }
        Map map = this.f29476i;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29476i.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public String toString() {
        return "Feedback{message='" + this.f29470a + "', contactEmail='" + this.f29471b + "', name='" + this.f29472c + "', associatedEventId=" + this.f29473d + ", replayId=" + this.f29474e + ", url='" + this.f29475f + "', unknown=" + this.f29476i + '}';
    }

    public C7555h(C7555h c7555h) {
        this.f29470a = c7555h.f29470a;
        this.f29471b = c7555h.f29471b;
        this.f29472c = c7555h.f29472c;
        this.f29473d = c7555h.f29473d;
        this.f29474e = c7555h.f29474e;
        this.f29475f = c7555h.f29475f;
        this.f29476i = AbstractC7680c.m33363b(c7555h.f29476i);
    }
}
