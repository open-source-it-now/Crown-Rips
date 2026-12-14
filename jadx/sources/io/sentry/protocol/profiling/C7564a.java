package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.protocol.C7537B;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.profiling.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7564a implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private List f29535a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private List f29536b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private List f29537c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private Map f29538d = new HashMap();

    /* JADX INFO: renamed from: e */
    private Map f29539e;

    /* JADX INFO: renamed from: io.sentry.protocol.profiling.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7564a mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            interfaceC7478j1.mo32315u();
            C7564a c7564a = new C7564a();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "frames":
                        List listMo32316u1 = interfaceC7478j1.mo32316u1(iLogger, new C7537B.a());
                        if (listMo32316u1 == null) {
                            break;
                        } else {
                            c7564a.f29537c = listMo32316u1;
                            break;
                        }
                        break;
                    case "stacks":
                        List list = (List) interfaceC7478j1.mo32308d1(iLogger, new c());
                        if (list == null) {
                            break;
                        } else {
                            c7564a.f29536b = list;
                            break;
                        }
                        break;
                    case "samples":
                        List listMo32316u2 = interfaceC7478j1.mo32316u1(iLogger, new C7565b.a());
                        if (listMo32316u2 == null) {
                            break;
                        } else {
                            c7564a.f29535a = listMo32316u2;
                            break;
                        }
                        break;
                    case "thread_metadata":
                        Map mapMo32311n0 = interfaceC7478j1.mo32311n0(iLogger, new C7566c.a());
                        if (mapMo32311n0 == null) {
                            break;
                        } else {
                            c7564a.f29538d = mapMo32311n0;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7564a.m32897e(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7564a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.protocol.profiling.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements InterfaceC7583r0 {
        private c() {
        }

        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            ArrayList arrayList = new ArrayList();
            interfaceC7478j1.mo32319z();
            while (interfaceC7478j1.hasNext()) {
                ArrayList arrayList2 = new ArrayList();
                interfaceC7478j1.mo32319z();
                while (interfaceC7478j1.hasNext()) {
                    arrayList2.add(Integer.valueOf(interfaceC7478j1.nextInt()));
                }
                interfaceC7478j1.mo32318w();
                arrayList.add(arrayList2);
            }
            interfaceC7478j1.mo32318w();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m32897e(Map map) {
        this.f29539e = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("samples").mo32394i(iLogger, this.f29535a);
        interfaceC7484k1.mo32397l("stacks").mo32394i(iLogger, this.f29536b);
        interfaceC7484k1.mo32397l("frames").mo32394i(iLogger, this.f29537c);
        interfaceC7484k1.mo32397l("thread_metadata").mo32394i(iLogger, this.f29538d);
        Map map = this.f29539e;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7484k1.mo32397l(str).mo32394i(iLogger, this.f29539e.get(str));
            }
        }
        interfaceC7484k1.mo32399q();
    }
}
