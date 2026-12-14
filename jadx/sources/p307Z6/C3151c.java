package p307Z6;

import android.support.v4.media.session.AbstractC3267b;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8075o;
import p259V6.C2676d;
import p259V6.C2677e;
import p370e7.AbstractC6169a;
import p370e7.C6170b;
import p370e7.C6186r;
import p409h8.C6763u;
import p421i7.AbstractC6848f;
import p421i7.C6850h;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p496o7.AbstractC8479d;
import p496o7.AbstractC8482g;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;

/* JADX INFO: renamed from: Z6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3151c extends AbstractC6848f {

    /* JADX INFO: renamed from: k */
    private final C2676d f11210k;

    /* JADX INFO: renamed from: l */
    private final String f11211l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC8064d f11212m;

    /* JADX INFO: renamed from: n */
    private final C8770b f11213n;

    /* JADX INFO: renamed from: o */
    private C6186r f11214o;

    /* JADX INFO: renamed from: p */
    private final List f11215p;

    /* JADX INFO: renamed from: q */
    private Map f11216q;

    /* JADX INFO: renamed from: r */
    private Map f11217r;

    /* JADX INFO: renamed from: s */
    private Map f11218s;

    /* JADX INFO: renamed from: t */
    private Map f11219t;

    /* JADX INFO: renamed from: Z6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f11220a = new a();

        a() {
            super(2, SharedObject.class, "onStartListeningToEvent", "onStartListeningToEvent(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12259b(SharedObject p10, String p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            p10.m26944F(p11);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m12259b((SharedObject) obj, (String) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Z6.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final b f11221a = new b();

        b() {
            super(2, SharedObject.class, "onStopListeningToEvent", "onStopListeningToEvent(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12260b(SharedObject p10, String p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            p10.m26945U(p11);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m12260b((SharedObject) obj, (String) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: Z6.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f11222a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3151c(C2676d appContext, String name, InterfaceC8064d ownerClass, C8770b ownerType, InterfaceC8764W interfaceC8764W) {
        super(interfaceC8764W);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ownerClass, "ownerClass");
        Intrinsics.checkNotNullParameter(ownerType, "ownerType");
        this.f11210k = appContext;
        this.f11211l = name;
        this.f11212m = ownerClass;
        this.f11213n = ownerType;
        this.f11215p = new ArrayList();
        this.f11216q = new LinkedHashMap();
        this.f11217r = new LinkedHashMap();
        this.f11218s = new LinkedHashMap();
        this.f11219t = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m12252u(InterfaceC8067g interfaceC8067g, Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
        ((Function2) interfaceC8067g).invoke(objArr[0], objArr[1]);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m12253v(Object[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: t */
    public final C3152d m12254t() {
        Object next;
        Object objM35233b;
        boolean zM34617b = Intrinsics.m34617b(this.f11212m, C8010F.m34599b(Unit.class));
        boolean z10 = !zM34617b && AbstractC8479d.m36660a(this.f11212m);
        boolean z11 = !zM34617b && AbstractC8482g.m36670a(this.f11212m);
        if (m29953n() != null && z10) {
            for (Pair pair : CollectionsKt.m34530p(AbstractC8213r.m35247a("__expo_onStartListeningToEvent", a.f11220a), AbstractC8213r.m35247a("__expo_onStopListeningToEvent", b.f11221a))) {
                String str = (String) pair.getFirst();
                final InterfaceC8067g interfaceC8067g = (InterfaceC8067g) pair.getSecond();
                C8770b c8770b = this.f11213n;
                C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b2 == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f11222a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b2 = new C8770b(c8884dM38013c, null);
                }
                C8770b[] c8770bArr = {c8770b, c8770b2};
                C8762U c8762u = C8762U.f32813a;
                C8760S c8760s = (C8760S) c8762u.m37531a().get(Unit.class);
                if (c8760s == null) {
                    InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Unit.class);
                    if (interfaceC8749GM37529a == null) {
                        interfaceC8749GM37529a = AbstractC8761T.m37530b(Unit.class, null);
                    }
                    C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                    c8762u.m37531a().put(Unit.class, c8760s2);
                    c8760s = c8760s2;
                }
                C6186r c6186r = new C6186r(str, c8770bArr, c8760s, new Function1() { // from class: Z6.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C3151c.m12252u(interfaceC8067g, (Object[]) obj);
                    }
                });
                c6186r.m26465d(false);
                m29955p().put(str, c6186r);
            }
        }
        C6850h c6850hM29949j = m29949j();
        List list = this.f11215p;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            while (it2.hasNext()) {
                next = ((C6850h) next).m29968i((C6850h) it2.next());
            }
        } else {
            next = null;
        }
        C6850h c6850hM29968i = c6850hM29949j.m29968i((C6850h) next);
        C2677e c2677eM29964e = c6850hM29968i.m29964e();
        while (c2677eM29964e.hasNext()) {
            AbstractC6169a abstractC6169a = (AbstractC6169a) c2677eM29964e.next();
            abstractC6169a.m26473l(this.f11213n.m37552g());
            abstractC6169a.m26472k(true);
        }
        if (!zM34617b && this.f11214o == null && !z11) {
            throw new IllegalArgumentException("constructor cannot be null");
        }
        C6186r c6186r2 = this.f11214o;
        if (c6186r2 == null) {
            C8770b[] c8770bArr2 = new C8770b[0];
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(Unit.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(Unit.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6186r2 = new C6186r("constructor", c8770bArr2, c8760s3, new Function1() { // from class: Z6.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3151c.m12253v((Object[]) obj);
                }
            });
        }
        C6186r c6186r3 = c6186r2;
        c6186r3.m26472k(true);
        c6186r3.m26473l(this.f11213n.m37552g());
        String str2 = this.f11211l;
        Map map = this.f11216q;
        Map map2 = this.f11217r;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map2.size()));
        Iterator it3 = map2.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            entry.getKey();
            AbstractC3267b.m12643a(entry.getValue());
            throw null;
        }
        Map mapO = AbstractC7944L.m34339o(map, linkedHashMap);
        Map map3 = this.f11218s;
        Map map4 = this.f11219t;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(map4.size()));
        for (Map.Entry entry2 : map4.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), ((C6170b) entry2.getValue()).m26474a());
        }
        return new C3152d(str2, c6186r3, mapO, AbstractC7944L.m34339o(map3, linkedHashMap2), c6850hM29968i, z11);
    }

    /* JADX INFO: renamed from: w */
    public final C8770b m12255w() {
        return this.f11213n;
    }

    /* JADX INFO: renamed from: x */
    public final Map m12256x() {
        return this.f11218s;
    }

    /* JADX INFO: renamed from: y */
    public final Map m12257y() {
        return this.f11216q;
    }

    /* JADX INFO: renamed from: z */
    public final void m12258z(C6186r c6186r) {
        this.f11214o = c6186r;
    }
}
