package io.sentry;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.n3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7517n3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private List f29299a;

    /* JADX INFO: renamed from: b */
    private Map f29300b;

    /* JADX INFO: renamed from: io.sentry.n3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7517n3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            List listMo32316u1 = null;
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals(FirebaseAnalytics.Param.ITEMS)) {
                    listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7504m3.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            if (listMo32316u1 != null) {
                C7517n3 c7517n3 = new C7517n3(listMo32316u1);
                c7517n3.m32484b(map);
                return c7517n3;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"items\"");
            iLogger.mo30529b(EnumC7422f3.ERROR, "Missing required field \"items\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public C7517n3(List list) {
        this.f29299a = list;
    }

    /* JADX INFO: renamed from: a */
    public List m32483a() {
        return this.f29299a;
    }

    /* JADX INFO: renamed from: b */
    public void m32484b(Map map) {
        this.f29300b = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l(FirebaseAnalytics.Param.ITEMS).mo32394i(iLogger, this.f29299a);
        Map map = this.f29300b;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29300b.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
