package p550s9;

import android.support.v4.media.session.AbstractC3267b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p034C9.AbstractC0367S;
import p046D9.AbstractC0473g;
import p046D9.AbstractC0474h;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1420r0;
import p141L8.C1360A;
import p141L8.C1368I;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1543c;
import p154M9.AbstractC1560b;
import p237T8.InterfaceC2378b;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: s9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9005e {

    /* JADX INFO: renamed from: a */
    private static final C7922f f33783a;

    /* JADX INFO: renamed from: s9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f33784a = new a();

        a() {
            super(1, InterfaceC1424t0.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC1424t0 p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return Boolean.valueOf(p10.mo5280q0());
        }
    }

    /* JADX INFO: renamed from: s9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1560b.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8009E f33785a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function1 f33786b;

        b(C8009E c8009e, Function1 function1) {
            this.f33785a = c8009e;
            this.f33786b = function1;
        }

        @Override // p154M9.AbstractC1560b.b, p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5864b(InterfaceC1387b current) {
            Intrinsics.checkNotNullParameter(current, "current");
            if (this.f33785a.f30725a == null && ((Boolean) this.f33786b.invoke(current)).booleanValue()) {
                this.f33785a.f30725a = current;
            }
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean mo4763c(InterfaceC1387b current) {
            Intrinsics.checkNotNullParameter(current, "current");
            return this.f33785a.f30725a == null;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InterfaceC1387b mo4762a() {
            return (InterfaceC1387b) this.f33785a.f30725a;
        }
    }

    static {
        C7922f c7922fM34180f = C7922f.m34180f("value");
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        f33783a = c7922fM34180f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Sequence m38581A(boolean z10, InterfaceC1387b interfaceC1387b) {
        Intrinsics.m34619d(interfaceC1387b);
        return m38608z(interfaceC1387b, z10);
    }

    /* JADX INFO: renamed from: B */
    public static final InterfaceC1393e m38582B(InterfaceC1367H interfaceC1367H, C7919c topLevelClassFqName, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.checkNotNullParameter(location, "location");
        topLevelClassFqName.m34149c();
        InterfaceC1399h interfaceC1399hMo153e = interfaceC1367H.mo2262Z(topLevelClassFqName.m34150d()).mo5194p().mo153e(topLevelClassFqName.m34152f(), location);
        if (interfaceC1399hMo153e instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo153e;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC1409m m38583a(InterfaceC1409m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo230b();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m38588f(InterfaceC1424t0 interfaceC1424t0) {
        Intrinsics.checkNotNullParameter(interfaceC1424t0, "<this>");
        Boolean boolM5862e = AbstractC1560b.m5862e(CollectionsKt.m34519e(interfaceC1424t0), C9001a.f33779a, a.f33784a);
        Intrinsics.checkNotNullExpressionValue(boolM5862e, "ifAny(...)");
        return boolM5862e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Iterable m38589g(InterfaceC1424t0 interfaceC1424t0) {
        Collection collectionMo2275e = interfaceC1424t0.mo2275e();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo2275e, 10));
        Iterator it = collectionMo2275e.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1424t0) it.next()).mo2263a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1387b m38590h(InterfaceC1387b interfaceC1387b, boolean z10, Function1 predicate) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return (InterfaceC1387b) AbstractC1560b.m5859b(CollectionsKt.m34519e(interfaceC1387b), new C9003c(z10), new b(new C8009E(), predicate));
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ InterfaceC1387b m38591i(InterfaceC1387b interfaceC1387b, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m38590h(interfaceC1387b, z10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Iterable m38592j(boolean z10, InterfaceC1387b interfaceC1387b) {
        Collection collectionMo2275e;
        if (z10) {
            interfaceC1387b = interfaceC1387b != null ? interfaceC1387b.mo2263a() : null;
        }
        return (interfaceC1387b == null || (collectionMo2275e = interfaceC1387b.mo2275e()) == null) ? CollectionsKt.m34527m() : collectionMo2275e;
    }

    /* JADX INFO: renamed from: k */
    public static final C7919c m38593k(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        C7920d c7920dM38598p = m38598p(interfaceC1409m);
        if (!c7920dM38598p.m34163f()) {
            c7920dM38598p = null;
        }
        if (c7920dM38598p != null) {
            return c7920dM38598p.m34169m();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC1393e m38594l(InterfaceC1543c interfaceC1543c) {
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        InterfaceC1399h interfaceC1399hMo267q = interfaceC1543c.getType().mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo267q;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC0989i m38595m(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return m38601s(interfaceC1409m).mo2265o();
    }

    /* JADX INFO: renamed from: n */
    public static final C7918b m38596n(InterfaceC1399h interfaceC1399h) {
        InterfaceC1409m interfaceC1409mMo230b;
        C7918b c7918bM38596n;
        if (interfaceC1399h != null && (interfaceC1409mMo230b = interfaceC1399h.mo230b()) != null) {
            if (interfaceC1409mMo230b instanceof InterfaceC1373N) {
                C7919c c7919cMo5180d = ((InterfaceC1373N) interfaceC1409mMo230b).mo5180d();
                C7922f name = interfaceC1399h.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return new C7918b(c7919cMo5180d, name);
            }
            if ((interfaceC1409mMo230b instanceof InterfaceC1401i) && (c7918bM38596n = m38596n((InterfaceC1399h) interfaceC1409mMo230b)) != null) {
                C7922f name2 = interfaceC1399h.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                return c7918bM38596n.m34137d(name2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final C7919c m38597o(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        C7919c c7919cM36740n = AbstractC8498i.m36740n(interfaceC1409m);
        Intrinsics.checkNotNullExpressionValue(c7919cM36740n, "getFqNameSafe(...)");
        return c7919cM36740n;
    }

    /* JADX INFO: renamed from: p */
    public static final C7920d m38598p(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        C7920d c7920dM36739m = AbstractC8498i.m36739m(interfaceC1409m);
        Intrinsics.checkNotNullExpressionValue(c7920dM36739m, "getFqName(...)");
        return c7920dM36739m;
    }

    /* JADX INFO: renamed from: q */
    public static final C1360A m38599q(InterfaceC1393e interfaceC1393e) {
        AbstractC1420r0 abstractC1420r0Mo244x0 = interfaceC1393e != null ? interfaceC1393e.mo244x0() : null;
        if (abstractC1420r0Mo244x0 instanceof C1360A) {
            return (C1360A) abstractC1420r0Mo244x0;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC0473g m38600r(InterfaceC1367H interfaceC1367H) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        AbstractC3267b.m12643a(interfaceC1367H.mo2269u0(AbstractC0474h.m1876a()));
        return AbstractC0473g.a.f1560a;
    }

    /* JADX INFO: renamed from: s */
    public static final InterfaceC1367H m38601s(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        InterfaceC1367H interfaceC1367HM36733g = AbstractC8498i.m36733g(interfaceC1409m);
        Intrinsics.checkNotNullExpressionValue(interfaceC1367HM36733g, "getContainingModule(...)");
        return interfaceC1367HM36733g;
    }

    /* JADX INFO: renamed from: t */
    public static final C1368I m38602t(InterfaceC1393e interfaceC1393e) {
        AbstractC1420r0 abstractC1420r0Mo244x0 = interfaceC1393e != null ? interfaceC1393e.mo244x0() : null;
        if (abstractC1420r0Mo244x0 instanceof C1368I) {
            return (C1368I) abstractC1420r0Mo244x0;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final Sequence m38603u(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return AbstractC8092j.m34808w(m38604v(interfaceC1409m), 1);
    }

    /* JADX INFO: renamed from: v */
    public static final Sequence m38604v(InterfaceC1409m interfaceC1409m) {
        Intrinsics.checkNotNullParameter(interfaceC1409m, "<this>");
        return AbstractC8092j.m34781n(interfaceC1409m, C9002b.f33780a);
    }

    /* JADX INFO: renamed from: w */
    public static final InterfaceC1387b m38605w(InterfaceC1387b interfaceC1387b) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        if (!(interfaceC1387b instanceof InterfaceC1383Y)) {
            return interfaceC1387b;
        }
        InterfaceC1384Z interfaceC1384ZMo5200z0 = ((InterfaceC1383Y) interfaceC1387b).mo5200z0();
        Intrinsics.checkNotNullExpressionValue(interfaceC1384ZMo5200z0, "getCorrespondingProperty(...)");
        return interfaceC1384ZMo5200z0;
    }

    /* JADX INFO: renamed from: x */
    public static final InterfaceC1393e m38606x(InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(interfaceC1393e, "<this>");
        for (AbstractC0367S abstractC0367S : interfaceC1393e.mo180s().mo1242L0().mo1399p()) {
            if (!AbstractC0989i.m3727c0(abstractC0367S)) {
                InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
                if (AbstractC8498i.m36749w(interfaceC1399hMo267q)) {
                    Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (InterfaceC1393e) interfaceC1399hMo267q;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m38607y(InterfaceC1367H interfaceC1367H) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        AbstractC3267b.m12643a(interfaceC1367H.mo2269u0(AbstractC0474h.m1876a()));
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static final Sequence m38608z(InterfaceC1387b interfaceC1387b, boolean z10) {
        Intrinsics.checkNotNullParameter(interfaceC1387b, "<this>");
        if (z10) {
            interfaceC1387b = interfaceC1387b.mo2263a();
        }
        Sequence sequenceS = AbstractC8092j.m34786s(interfaceC1387b);
        Collection collectionMo2275e = interfaceC1387b.mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        return AbstractC8092j.m34799M(sequenceS, AbstractC8092j.m34789C(CollectionsKt.m34269X(collectionMo2275e), new C9004d(z10)));
    }
}
