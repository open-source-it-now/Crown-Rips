package io.sentry.protocol;

import io.sentry.C7725w3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7551d implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private C7567q f29427a;

    /* JADX INFO: renamed from: b */
    private List f29428b;

    /* JADX INFO: renamed from: c */
    private Map f29429c;

    /* JADX INFO: renamed from: io.sentry.protocol.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7551d mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7551d c7551d = new C7551d();
            interfaceC7478j1.mo32315u();
            HashMap map = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                if (strMo32320z0.equals("images")) {
                    c7551d.f29428b = interfaceC7478j1.mo32316u1(iLogger, new DebugImage.C7540a());
                } else if (strMo32320z0.equals("sdk_info")) {
                    c7551d.f29427a = (C7567q) interfaceC7478j1.mo32308d1(iLogger, new C7567q.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    interfaceC7478j1.mo32313p0(iLogger, map, strMo32320z0);
                }
            }
            interfaceC7478j1.mo32314q();
            c7551d.m32721f(map);
            return c7551d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C7551d m32718c(C7551d c7551d, C7725w3 c7725w3) {
        ArrayList arrayList = new ArrayList();
        if (c7725w3.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(c7725w3.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : c7725w3.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (c7551d == null) {
            c7551d = new C7551d();
        }
        if (c7551d.m32719d() == null) {
            c7551d.m32720e(arrayList);
            return c7551d;
        }
        c7551d.m32719d().addAll(arrayList);
        return c7551d;
    }

    /* JADX INFO: renamed from: d */
    public List m32719d() {
        return this.f29428b;
    }

    /* JADX INFO: renamed from: e */
    public void m32720e(List list) {
        this.f29428b = list != null ? new ArrayList(list) : null;
    }

    /* JADX INFO: renamed from: f */
    public void m32721f(Map map) {
        this.f29429c = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        if (this.f29427a != null) {
            interfaceC7484k1.mo32397l("sdk_info").mo32394i(iLogger, this.f29427a);
        }
        if (this.f29428b != null) {
            interfaceC7484k1.mo32397l("images").mo32394i(iLogger, this.f29428b);
        }
        Map map = this.f29429c;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29429c.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
