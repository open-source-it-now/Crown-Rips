package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.C7408d3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: io.sentry.protocol.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7568r implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private String f29552a;

    /* JADX INFO: renamed from: b */
    private String f29553b;

    /* JADX INFO: renamed from: c */
    private Set f29554c;

    /* JADX INFO: renamed from: d */
    private Set f29555d;

    /* JADX INFO: renamed from: e */
    private Map f29556e;

    /* JADX INFO: renamed from: io.sentry.protocol.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7568r mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            interfaceC7478j1.mo32315u();
            String strMo32300I = null;
            String strMo32300I2 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "name":
                        strMo32300I = interfaceC7478j1.mo32300I();
                        break;
                    case "version":
                        strMo32300I2 = interfaceC7478j1.mo32300I();
                        break;
                    case "packages":
                        List listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7575y.a());
                        if (listMo32316u1 == null) {
                            break;
                        } else {
                            arrayList.addAll(listMo32316u1);
                            break;
                        }
                        break;
                    case "integrations":
                        List list = (List) interfaceC7478j1.mo32312n1();
                        if (list == null) {
                            break;
                        } else {
                            arrayList2.addAll(list);
                            break;
                        }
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
            if (strMo32300I == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strMo32300I2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
                iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"version\"", illegalStateException2);
                throw illegalStateException2;
            }
            C7568r c7568r = new C7568r(strMo32300I, strMo32300I2);
            c7568r.f29554c = new CopyOnWriteArraySet(arrayList);
            c7568r.f29555d = new CopyOnWriteArraySet(arrayList2);
            c7568r.m32926j(map);
            return c7568r;
        }
    }

    public C7568r(String str, String str2) {
        this.f29552a = (String) AbstractC7706w.m33458c(str, "name is required.");
        this.f29553b = (String) AbstractC7706w.m33458c(str2, "version is required.");
    }

    /* JADX INFO: renamed from: l */
    public static C7568r m32918l(C7568r c7568r, String str, String str2) {
        AbstractC7706w.m33458c(str, "name is required.");
        AbstractC7706w.m33458c(str2, "version is required.");
        if (c7568r == null) {
            return new C7568r(str, str2);
        }
        c7568r.m32925i(str);
        c7568r.m32927k(str2);
        return c7568r;
    }

    /* JADX INFO: renamed from: c */
    public void m32919c(String str) {
        C7408d3.m32082d().m32083a(str);
    }

    /* JADX INFO: renamed from: d */
    public void m32920d(String str, String str2) {
        C7408d3.m32082d().m32084b(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public Set m32921e() {
        Set set = this.f29555d;
        return set != null ? set : C7408d3.m32082d().m32086e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7568r.class == obj.getClass()) {
            C7568r c7568r = (C7568r) obj;
            if (this.f29552a.equals(c7568r.f29552a) && this.f29553b.equals(c7568r.f29553b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public String m32922f() {
        return this.f29552a;
    }

    /* JADX INFO: renamed from: g */
    public Set m32923g() {
        Set set = this.f29554c;
        return set != null ? set : C7408d3.m32082d().m32087f();
    }

    /* JADX INFO: renamed from: h */
    public String m32924h() {
        return this.f29553b;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29552a, this.f29553b);
    }

    /* JADX INFO: renamed from: i */
    public void m32925i(String str) {
        this.f29552a = (String) AbstractC7706w.m33458c(str, "name is required.");
    }

    /* JADX INFO: renamed from: j */
    public void m32926j(Map map) {
        this.f29556e = map;
    }

    /* JADX INFO: renamed from: k */
    public void m32927k(String str) {
        this.f29553b = (String) AbstractC7706w.m33458c(str, "version is required.");
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l(AppMeasurementSdk.ConditionalUserProperty.NAME).mo32388c(this.f29552a);
        interfaceC7484k1.mo32397l("version").mo32388c(this.f29553b);
        Set setM32923g = m32923g();
        Set setM32921e = m32921e();
        if (!setM32923g.isEmpty()) {
            interfaceC7484k1.mo32397l("packages").mo32394i(iLogger, setM32923g);
        }
        if (!setM32921e.isEmpty()) {
            interfaceC7484k1.mo32397l("integrations").mo32394i(iLogger, setM32921e);
        }
        Map map = this.f29556e;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29556e.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
