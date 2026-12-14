package p347c9;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0367S;
import p046D9.C0485s;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0838q;
import p082G9.InterfaceC0841t;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1541a;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p249U8.C2524E;
import p249U8.C2544d;
import p249U8.C2563w;
import p249U8.EnumC2543c;
import p273W8.InterfaceC2773g;
import p285X8.C2873k;
import p297Y8.C3033c0;
import p297Y8.C3040j;
import p449k9.C7920d;
import p498o9.AbstractC8498i;

/* JADX INFO: renamed from: c9.o0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C4143o0 extends AbstractC4120d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1541a f16894a;

    /* JADX INFO: renamed from: b */
    private final boolean f16895b;

    /* JADX INFO: renamed from: c */
    private final C2873k f16896c;

    /* JADX INFO: renamed from: d */
    private final EnumC2543c f16897d;

    /* JADX INFO: renamed from: e */
    private final boolean f16898e;

    public /* synthetic */ C4143o0(InterfaceC1541a interfaceC1541a, boolean z10, C2873k c2873k, EnumC2543c enumC2543c, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1541a, z10, c2873k, enumC2543c, (i10 & 16) != 0 ? false : z11);
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: B */
    public boolean mo18512B(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return AbstractC0989i.m3731e0((AbstractC0367S) interfaceC0830i);
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: C */
    public boolean mo18513C() {
        return this.f16895b;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: D */
    public boolean mo18514D(InterfaceC0830i interfaceC0830i, InterfaceC0830i other) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f16896c.m11226a().m11201k().mo1863d((AbstractC0367S) interfaceC0830i, (AbstractC0367S) other);
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: E */
    public boolean mo18515E(InterfaceC0838q interfaceC0838q) {
        Intrinsics.checkNotNullParameter(interfaceC0838q, "<this>");
        return interfaceC0838q instanceof C3033c0;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: F */
    public boolean mo18516F(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return ((AbstractC0367S) interfaceC0830i).mo1379O0() instanceof C4132j;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public boolean mo18518l(InterfaceC1543c interfaceC1543c, InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC1543c, "<this>");
        if ((interfaceC1543c instanceof InterfaceC2773g) && ((InterfaceC2773g) interfaceC1543c).mo10616i()) {
            return true;
        }
        if ((interfaceC1543c instanceof C3040j) && !mo18526u() && (((C3040j) interfaceC1543c).m11745m() || mo18522q() == EnumC2543c.TYPE_PARAMETER_BOUNDS)) {
            return true;
        }
        return interfaceC0830i != null && AbstractC0989i.m3746r0((AbstractC0367S) interfaceC0830i) && mo18519m().m9921p(interfaceC1543c) && !this.f16896c.m11226a().m11207q().mo11217c();
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C2544d mo18519m() {
        return this.f16896c.m11226a().m11191a();
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public AbstractC0367S mo18527v(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return AbstractC0358L0.m1373a((AbstractC0367S) interfaceC0830i);
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public InterfaceC0841t mo18511A() {
        return C0485s.f1585a;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: n */
    public Iterable mo18520n(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return ((AbstractC0367S) interfaceC0830i).getAnnotations();
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: p */
    public Iterable mo18521p() {
        InterfaceC1548h annotations;
        InterfaceC1541a interfaceC1541a = this.f16894a;
        return (interfaceC1541a == null || (annotations = interfaceC1541a.getAnnotations()) == null) ? CollectionsKt.m34527m() : annotations;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: q */
    public EnumC2543c mo18522q() {
        return this.f16897d;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: r */
    public C2524E mo18523r() {
        return this.f16896c.m11227b();
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: s */
    public boolean mo18524s() {
        InterfaceC1541a interfaceC1541a = this.f16894a;
        return (interfaceC1541a instanceof InterfaceC1424t0) && ((InterfaceC1424t0) interfaceC1541a).mo5278g0() != null;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: t */
    protected C4136l mo18525t(C4136l c4136l, C2563w c2563w) {
        C4136l c4136lM18652b;
        if (c4136l != null && (c4136lM18652b = C4136l.m18652b(c4136l, EnumC4134k.NOT_NULL, false, 2, null)) != null) {
            return c4136lM18652b;
        }
        if (c2563w != null) {
            return c2563w.m9975d();
        }
        return null;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: u */
    public boolean mo18526u() {
        return this.f16896c.m11226a().m11207q().mo11218d();
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: x */
    public C7920d mo18529x(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC1393e interfaceC1393eM1345f = AbstractC0354J0.m1345f((AbstractC0367S) interfaceC0830i);
        if (interfaceC1393eM1345f != null) {
            return AbstractC8498i.m36739m(interfaceC1393eM1345f);
        }
        return null;
    }

    @Override // p347c9.AbstractC4120d
    /* JADX INFO: renamed from: z */
    public boolean mo18530z() {
        return this.f16898e;
    }

    public C4143o0(InterfaceC1541a interfaceC1541a, boolean z10, C2873k containerContext, EnumC2543c containerApplicabilityType, boolean z11) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(containerApplicabilityType, "containerApplicabilityType");
        this.f16894a = interfaceC1541a;
        this.f16895b = z10;
        this.f16896c = containerContext;
        this.f16897d = containerApplicabilityType;
        this.f16898e = z11;
    }
}
