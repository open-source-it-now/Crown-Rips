package p624y9;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0074m;
import p105I8.C0995o;
import p141L8.AbstractC1378T;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p165N8.InterfaceC1745b;
import p386f9.C6508c;
import p386f9.C6526u;
import p386f9.C6529x;
import p410h9.AbstractC6766a;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;

/* JADX INFO: renamed from: y9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9451l {

    /* JADX INFO: renamed from: c */
    public static final b f35375c = new b(null);

    /* JADX INFO: renamed from: d */
    private static final Set f35376d = AbstractC7953V.m34363d(C7918b.f30495d.m34146c(C0995o.a.f3192d.m34169m()));

    /* JADX INFO: renamed from: a */
    private final C9453n f35377a;

    /* JADX INFO: renamed from: b */
    private final Function1 f35378b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y9.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final C7918b f35379a;

        /* JADX INFO: renamed from: b */
        private final C9448i f35380b;

        public a(C7918b classId, C9448i c9448i) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f35379a = classId;
            this.f35380b = c9448i;
        }

        /* JADX INFO: renamed from: a */
        public final C9448i m40181a() {
            return this.f35380b;
        }

        /* JADX INFO: renamed from: b */
        public final C7918b m40182b() {
            return this.f35379a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.m34617b(this.f35379a, ((a) obj).f35379a);
        }

        public int hashCode() {
            return this.f35379a.hashCode();
        }
    }

    /* JADX INFO: renamed from: y9.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m40183a() {
            return C9451l.f35376d;
        }

        private b() {
        }
    }

    public C9451l(C9453n components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f35377a = components;
        this.f35378b = components.m40206u().mo772i(new C9450k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final InterfaceC1393e m40177c(C9451l c9451l, a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return c9451l.m40178d(key);
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC1393e m40178d(a aVar) {
        Object next;
        C9455p c9455pM40186a;
        InterfaceC1373N interfaceC1373N;
        C7918b c7918bM40182b = aVar.m40182b();
        Iterator it = this.f35377a.m40197l().iterator();
        while (it.hasNext()) {
            InterfaceC1393e interfaceC1393eMo4175b = ((InterfaceC1745b) it.next()).mo4175b(c7918bM40182b);
            if (interfaceC1393eMo4175b != null) {
                return interfaceC1393eMo4175b;
            }
        }
        if (f35376d.contains(c7918bM40182b)) {
            return null;
        }
        C9448i c9448iM40181a = aVar.m40181a();
        if (c9448iM40181a == null && (c9448iM40181a = this.f35377a.m40190e().mo25763a(c7918bM40182b)) == null) {
            return null;
        }
        InterfaceC6769d interfaceC6769dM40171a = c9448iM40181a.m40171a();
        C6508c c6508cM40172b = c9448iM40181a.m40172b();
        AbstractC6766a abstractC6766aM40173c = c9448iM40181a.m40173c();
        InterfaceC1400h0 interfaceC1400h0M40174d = c9448iM40181a.m40174d();
        C7918b c7918bM34138e = c7918bM40182b.m34138e();
        if (c7918bM34138e != null) {
            InterfaceC1393e interfaceC1393eM40179f = m40179f(this, c7918bM34138e, null, 2, null);
            C0074m c0074m = interfaceC1393eM40179f instanceof C0074m ? (C0074m) interfaceC1393eM40179f : null;
            if (c0074m == null || !c0074m.m238i1(c7918bM40182b.m34141h())) {
                return null;
            }
            c9455pM40186a = c0074m.m231b1();
        } else {
            Iterator it2 = AbstractC1378T.m5191c(this.f35377a.m40204s(), c7918bM40182b.m34139f()).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                interfaceC1373N = (InterfaceC1373N) next;
                if (!(interfaceC1373N instanceof AbstractC9457r)) {
                    break;
                }
            } while (!((AbstractC9457r) interfaceC1373N).m40227I0(c7918bM40182b.m34141h()));
            InterfaceC1373N interfaceC1373N2 = (InterfaceC1373N) next;
            if (interfaceC1373N2 == null) {
                return null;
            }
            C9453n c9453n = this.f35377a;
            C6526u c6526uM27867m1 = c6508cM40172b.m27867m1();
            Intrinsics.checkNotNullExpressionValue(c6526uM27867m1, "getTypeTable(...)");
            C6773h c6773h = new C6773h(c6526uM27867m1);
            C6774i.a aVar2 = C6774i.f26852b;
            C6529x c6529xM27869o1 = c6508cM40172b.m27869o1();
            Intrinsics.checkNotNullExpressionValue(c6529xM27869o1, "getVersionRequirementTable(...)");
            c9455pM40186a = c9453n.m40186a(interfaceC1373N2, interfaceC6769dM40171a, c6773h, aVar2.m29670a(c6529xM27869o1), abstractC6766aM40173c, null);
            abstractC6766aM40173c = abstractC6766aM40173c;
        }
        return new C0074m(c9455pM40186a, c6508cM40172b, interfaceC6769dM40171a, abstractC6766aM40173c, interfaceC1400h0M40174d);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ InterfaceC1393e m40179f(C9451l c9451l, C7918b c7918b, C9448i c9448i, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c9448i = null;
        }
        return c9451l.m40180e(c7918b, c9448i);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1393e m40180e(C7918b classId, C9448i c9448i) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return (InterfaceC1393e) this.f35378b.invoke(new a(classId, c9448i));
    }
}
