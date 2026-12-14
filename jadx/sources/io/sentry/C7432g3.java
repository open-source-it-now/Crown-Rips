package io.sentry;

import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.g3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7432g3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: a */
    private int f29133a;

    /* JADX INFO: renamed from: b */
    private String f29134b;

    /* JADX INFO: renamed from: c */
    private String f29135c;

    /* JADX INFO: renamed from: d */
    private String f29136d;

    /* JADX INFO: renamed from: e */
    private Long f29137e;

    /* JADX INFO: renamed from: f */
    private Map f29138f;

    /* JADX INFO: renamed from: io.sentry.g3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7432g3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            C7432g3 c7432g3 = new C7432g3();
            interfaceC7478j1.mo32315u();
            ConcurrentHashMap concurrentHashMap = null;
            while (interfaceC7478j1.peek() == EnumC7718b.NAME) {
                String strMo32320z0 = interfaceC7478j1.mo32320z0();
                strMo32320z0.getClass();
                switch (strMo32320z0) {
                    case "package_name":
                        c7432g3.f29135c = interfaceC7478j1.mo32309f0();
                        break;
                    case "thread_id":
                        c7432g3.f29137e = interfaceC7478j1.mo32305V();
                        break;
                    case "address":
                        c7432g3.f29134b = interfaceC7478j1.mo32309f0();
                        break;
                    case "class_name":
                        c7432g3.f29136d = interfaceC7478j1.mo32309f0();
                        break;
                    case "type":
                        c7432g3.f29133a = interfaceC7478j1.nextInt();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        interfaceC7478j1.mo32313p0(iLogger, concurrentHashMap, strMo32320z0);
                        break;
                }
            }
            c7432g3.m32234m(concurrentHashMap);
            interfaceC7478j1.mo32314q();
            return c7432g3;
        }
    }

    public C7432g3() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7432g3.class != obj.getClass()) {
            return false;
        }
        return AbstractC7706w.m33456a(this.f29134b, ((C7432g3) obj).f29134b);
    }

    /* JADX INFO: renamed from: f */
    public String m32227f() {
        return this.f29134b;
    }

    /* JADX INFO: renamed from: g */
    public int m32228g() {
        return this.f29133a;
    }

    /* JADX INFO: renamed from: h */
    public void m32229h(String str) {
        this.f29134b = str;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29134b);
    }

    /* JADX INFO: renamed from: i */
    public void m32230i(String str) {
        this.f29136d = str;
    }

    /* JADX INFO: renamed from: j */
    public void m32231j(String str) {
        this.f29135c = str;
    }

    /* JADX INFO: renamed from: k */
    public void m32232k(Long l10) {
        this.f29137e = l10;
    }

    /* JADX INFO: renamed from: l */
    public void m32233l(int i10) {
        this.f29133a = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m32234m(Map map) {
        this.f29138f = map;
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32400u();
        interfaceC7484k1.mo32397l("type").mo32386a(this.f29133a);
        if (this.f29134b != null) {
            interfaceC7484k1.mo32397l("address").mo32388c(this.f29134b);
        }
        if (this.f29135c != null) {
            interfaceC7484k1.mo32397l("package_name").mo32388c(this.f29135c);
        }
        if (this.f29136d != null) {
            interfaceC7484k1.mo32397l("class_name").mo32388c(this.f29136d);
        }
        if (this.f29137e != null) {
            interfaceC7484k1.mo32397l("thread_id").mo32393h(this.f29137e);
        }
        Map map = this.f29138f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f29138f.get(str);
                interfaceC7484k1.mo32397l(str);
                interfaceC7484k1.mo32394i(iLogger, obj);
            }
        }
        interfaceC7484k1.mo32399q();
    }

    public C7432g3(C7432g3 c7432g3) {
        this.f29133a = c7432g3.f29133a;
        this.f29134b = c7432g3.f29134b;
        this.f29135c = c7432g3.f29135c;
        this.f29136d = c7432g3.f29136d;
        this.f29137e = c7432g3.f29137e;
        this.f29138f = AbstractC7680c.m33363b(c7432g3.f29138f);
    }
}
