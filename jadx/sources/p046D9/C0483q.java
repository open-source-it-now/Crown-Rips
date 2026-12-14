package p046D9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.C0387g;
import p034C9.C0416u0;
import p498o9.C8504o;

/* JADX INFO: renamed from: D9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0483q implements InterfaceC0482p {

    /* JADX INFO: renamed from: c */
    private final AbstractC0473g f1581c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0472f f1582d;

    /* JADX INFO: renamed from: e */
    private final C8504o f1583e;

    public C0483q(AbstractC0473g kotlinTypeRefiner, AbstractC0472f kotlinTypePreparator) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f1581c = kotlinTypeRefiner;
        this.f1582d = kotlinTypePreparator;
        C8504o c8504oM36790m = C8504o.m36790m(mo1901c());
        Intrinsics.checkNotNullExpressionValue(c8504oM36790m, "createWithTypeRefiner(...)");
        this.f1583e = c8504oM36790m;
    }

    @Override // p046D9.InterfaceC0482p
    /* JADX INFO: renamed from: a */
    public C8504o mo1900a() {
        return this.f1583e;
    }

    @Override // p046D9.InterfaceC0471e
    /* JADX INFO: renamed from: b */
    public boolean mo1862b(AbstractC0367S subtype, AbstractC0367S supertype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        return m1905g(AbstractC0467a.m1779b(true, false, null, m1904f(), mo1901c(), 6, null), subtype.mo1379O0(), supertype.mo1379O0());
    }

    @Override // p046D9.InterfaceC0482p
    /* JADX INFO: renamed from: c */
    public AbstractC0473g mo1901c() {
        return this.f1581c;
    }

    @Override // p046D9.InterfaceC0471e
    /* JADX INFO: renamed from: d */
    public boolean mo1863d(AbstractC0367S a10, AbstractC0367S b10) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return m1903e(AbstractC0467a.m1779b(false, false, null, m1904f(), mo1901c(), 6, null), a10.mo1379O0(), b10.mo1379O0());
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1903e(C0416u0 c0416u0, AbstractC0360M0 a10, AbstractC0360M0 b10) {
        Intrinsics.checkNotNullParameter(c0416u0, "<this>");
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return C0387g.f1390a.m1468m(c0416u0, a10, b10);
    }

    /* JADX INFO: renamed from: f */
    public AbstractC0472f m1904f() {
        return this.f1582d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1905g(C0416u0 c0416u0, AbstractC0360M0 subType, AbstractC0360M0 superType) {
        Intrinsics.checkNotNullParameter(c0416u0, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return C0387g.m1462v(C0387g.f1390a, c0416u0, subType, superType, false, 8, null);
    }

    public /* synthetic */ C0483q(AbstractC0473g abstractC0473g, AbstractC0472f abstractC0472f, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0473g, (i10 & 2) != 0 ? AbstractC0472f.a.f1559a : abstractC0472f);
    }
}
