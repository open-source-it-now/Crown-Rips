package p421i7;

import android.support.v4.media.session.AbstractC3267b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.InterfaceC2691s;
import p345c7.C4083f;
import p370e7.AbstractC6175g;
import p370e7.C6170b;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;

/* JADX INFO: renamed from: i7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6848f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8764W f27121a;

    /* JADX INFO: renamed from: c */
    private C4083f f27123c;

    /* JADX INFO: renamed from: b */
    private Function0 f27122b = new Function0() { // from class: i7.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractC6848f.m29941q();
        }
    };

    /* JADX INFO: renamed from: d */
    private Map f27124d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    private Map f27125e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    private Map f27126f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    private Map f27127g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    private Map f27128h = new LinkedHashMap();

    /* JADX INFO: renamed from: i */
    private Map f27129i = new LinkedHashMap();

    /* JADX INFO: renamed from: j */
    private final List f27130j = new ArrayList();

    /* JADX INFO: renamed from: i7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function2 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6846d.d f27132b;

        public a(C6846d.d dVar) {
            this.f27132b = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m29956a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String str = (String) promise;
            Iterator it = AbstractC6848f.this.f27130j.iterator();
            while (it.hasNext()) {
                ((C6846d) it.next()).m29933a(this.f27132b, str);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m29956a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: i7.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f27133a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: i7.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6846d.d f27135b;

        public c(C6846d.d dVar) {
            this.f27135b = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            String str = (String) objArr[0];
            Iterator it = AbstractC6848f.this.f27130j.iterator();
            while (it.hasNext()) {
                ((C6846d) it.next()).m29933a(this.f27135b, str);
            }
            return Unit.f30640a;
        }
    }

    public AbstractC6848f(InterfaceC8764W interfaceC8764W) {
        this.f27121a = interfaceC8764W;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Map m29941q() {
        return AbstractC7944L.m34333i();
    }

    /* JADX INFO: renamed from: b */
    public final C6170b m29942b(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C6170b c6170b = new C6170b(name, this.f27121a);
        this.f27127g.put(name, c6170b);
        return c6170b;
    }

    /* JADX INFO: renamed from: c */
    public final void m29943c(Function0 legacyConstantsProvider) {
        Intrinsics.checkNotNullParameter(legacyConstantsProvider, "legacyConstantsProvider");
        this.f27122b = legacyConstantsProvider;
    }

    /* JADX INFO: renamed from: d */
    public final void m29944d(String... events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.f27123c = new C4083f((String[]) AbstractC7967j.m34408d(events).toArray(new String[0]));
    }

    /* JADX INFO: renamed from: e */
    public final void m29945e(String eventName, Function0 body) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f27130j.add(new C6846d(C6846d.d.StartObserving, new C6846d.c(eventName), body));
    }

    /* JADX INFO: renamed from: f */
    public final void m29946f(Function0 body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f27130j.add(new C6846d(C6846d.d.StartObserving, C6846d.a.f27114a, body));
    }

    /* JADX INFO: renamed from: g */
    public final void m29947g(String eventName, Function0 body) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f27130j.add(new C6846d(C6846d.d.StopObserving, new C6846d.c(eventName), body));
    }

    /* JADX INFO: renamed from: h */
    public final void m29948h(Function0 body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f27130j.add(new C6846d(C6846d.d.StopObserving, C6846d.a.f27114a, body));
    }

    /* JADX INFO: renamed from: j */
    public final C6850h m29949j() {
        Object objM35233b;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Iterator<E> it = C6846d.d.m29937b().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C6846d.d dVar = (C6846d.d) it.next();
            if (!this.f27126f.containsKey(dVar.m29938c())) {
                String strM29938c = dVar.m29938c();
                if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                    c6174f = new C6174f(strM29938c, new C8770b[0], new a(dVar));
                } else {
                    InterfaceC8764W interfaceC8764WM29952m = m29952m();
                    C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                    if (c8770b == null) {
                        try {
                            C8208m.a aVar = C8208m.f31136b;
                            objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), b.f27133a));
                        } catch (Throwable th) {
                            C8208m.a aVar2 = C8208m.f31136b;
                            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                        C8884d c8884dM38013c = (C8884d) (C8208m.m35237f(objM35233b) ? null : objM35233b);
                        if (c8884dM38013c == null) {
                            c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                        }
                        c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                    }
                    C8770b[] c8770bArr = {c8770b};
                    c cVar = new c(dVar);
                    if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                        c6182n = new C6180l(strM29938c, c8770bArr, cVar);
                    } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                        c6182n = new C6176h(strM29938c, c8770bArr, cVar);
                    } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                        c6182n = new C6177i(strM29938c, c8770bArr, cVar);
                    } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                        c6182n = new C6178j(strM29938c, c8770bArr, cVar);
                    } else {
                        c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n(strM29938c, c8770bArr, cVar) : new C6187s(strM29938c, c8770bArr, cVar);
                    }
                    c6174f = c6182n;
                }
                m29950k().put(strM29938c, c6174f);
            }
        }
        Map map = this.f27126f;
        Map map2 = this.f27127g;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C6170b) entry.getValue()).m26474a());
        }
        Map mapV = AbstractC7944L.m34346v(AbstractC7944L.m34339o(map, linkedHashMap));
        Function0 function0 = this.f27122b;
        Map map3 = this.f27124d;
        Map map4 = this.f27125e;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(map4.size()));
        Iterator it2 = map4.entrySet().iterator();
        if (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            entry2.getKey();
            AbstractC3267b.m12643a(entry2.getValue());
            throw null;
        }
        Map mapO = AbstractC7944L.m34339o(map3, linkedHashMap2);
        C4083f c4083f = this.f27123c;
        Map map5 = this.f27128h;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(AbstractC7944L.m34329e(map5.size()));
        for (Map.Entry entry3 : map5.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), ((C6854l) entry3.getValue()).m29974a());
        }
        Map map6 = this.f27129i;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(AbstractC7944L.m34329e(map6.size()));
        for (Map.Entry entry4 : map6.entrySet()) {
            linkedHashMap4.put(entry4.getKey(), ((C6845c) entry4.getValue()).m29931a());
        }
        return new C6850h(function0, mapO, mapV, c4083f, linkedHashMap3, linkedHashMap4);
    }

    /* JADX INFO: renamed from: k */
    public final Map m29950k() {
        return this.f27126f;
    }

    /* JADX INFO: renamed from: l */
    public final Map m29951l() {
        return this.f27129i;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC8764W m29952m() {
        return this.f27121a;
    }

    /* JADX INFO: renamed from: n */
    public final C4083f m29953n() {
        return this.f27123c;
    }

    /* JADX INFO: renamed from: o */
    public final Map m29954o() {
        return this.f27128h;
    }

    /* JADX INFO: renamed from: p */
    public final Map m29955p() {
        return this.f27124d;
    }
}
