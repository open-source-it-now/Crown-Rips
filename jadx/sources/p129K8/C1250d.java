package p129K8;

import java.util.Collection;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p141L8.InterfaceC1393e;
import p449k9.C7918b;
import p449k9.C7919c;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: K8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1250d {

    /* JADX INFO: renamed from: a */
    public static final C1250d f4118a = new C1250d();

    private C1250d() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ InterfaceC1393e m4696f(C1250d c1250d, C7919c c7919c, AbstractC0989i abstractC0989i, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return c1250d.m4701e(c7919c, abstractC0989i, num);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1393e m4697a(InterfaceC1393e mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        C7919c c7919cM4690o = C1249c.f4098a.m4690o(AbstractC8498i.m36739m(mutable));
        if (c7919cM4690o != null) {
            InterfaceC1393e interfaceC1393eM3788p = AbstractC9005e.m38595m(mutable).m3788p(c7919cM4690o);
            Intrinsics.checkNotNullExpressionValue(interfaceC1393eM3788p, "getBuiltInClassByFqName(...)");
            return interfaceC1393eM3788p;
        }
        throw new IllegalArgumentException("Given class " + mutable + " is not a mutable collection");
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1393e m4698b(InterfaceC1393e readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        C7919c c7919cM4691p = C1249c.f4098a.m4691p(AbstractC8498i.m36739m(readOnly));
        if (c7919cM4691p != null) {
            InterfaceC1393e interfaceC1393eM3788p = AbstractC9005e.m38595m(readOnly).m3788p(c7919cM4691p);
            Intrinsics.checkNotNullExpressionValue(interfaceC1393eM3788p, "getBuiltInClassByFqName(...)");
            return interfaceC1393eM3788p;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4699c(InterfaceC1393e mutable) {
        Intrinsics.checkNotNullParameter(mutable, "mutable");
        return C1249c.f4098a.m4686k(AbstractC8498i.m36739m(mutable));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4700d(InterfaceC1393e readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        return C1249c.f4098a.m4687l(AbstractC8498i.m36739m(readOnly));
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1393e m4701e(C7919c fqName, AbstractC0989i builtIns, Integer num) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        C7918b c7918bM4688m = (num == null || !Intrinsics.m34617b(fqName, C1249c.f4098a.m4684h())) ? C1249c.f4098a.m4688m(fqName) : C0995o.m3819a(num.intValue());
        if (c7918bM4688m != null) {
            return builtIns.m3788p(c7918bM4688m.m34135a());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Collection m4702g(C7919c fqName, AbstractC0989i builtIns) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        InterfaceC1393e interfaceC1393eM4696f = m4696f(this, fqName, builtIns, null, 4, null);
        if (interfaceC1393eM4696f == null) {
            return AbstractC7953V.m34364e();
        }
        C7919c c7919cM4691p = C1249c.f4098a.m4691p(AbstractC9005e.m38598p(interfaceC1393eM4696f));
        return c7919cM4691p == null ? AbstractC7953V.m34363d(interfaceC1393eM4696f) : CollectionsKt.m34530p(interfaceC1393eM4696f, builtIns.m3788p(c7919cM4691p));
    }
}
