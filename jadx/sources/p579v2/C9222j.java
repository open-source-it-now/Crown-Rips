package p579v2;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9222j extends AbstractC9220h {

    /* JADX INFO: renamed from: A */
    private long f34689A;

    /* JADX INFO: renamed from: B */
    private long f34690B;

    /* JADX INFO: renamed from: C */
    private long f34691C;

    /* JADX INFO: renamed from: D */
    private boolean f34692D;

    /* JADX INFO: renamed from: E */
    private int f34693E;

    /* JADX INFO: renamed from: F */
    private int f34694F;

    /* JADX INFO: renamed from: G */
    private Throwable f34695G;

    /* JADX INFO: renamed from: H */
    private EnumC9217e f34696H;

    /* JADX INFO: renamed from: I */
    private EnumC9226n f34697I;

    /* JADX INFO: renamed from: J */
    private long f34698J;

    /* JADX INFO: renamed from: K */
    private long f34699K;

    /* JADX INFO: renamed from: L */
    private InterfaceC9214b.a f34700L;

    /* JADX INFO: renamed from: s */
    private String f34701s;

    /* JADX INFO: renamed from: t */
    private String f34702t;

    /* JADX INFO: renamed from: u */
    private Object f34703u;

    /* JADX INFO: renamed from: v */
    private Object f34704v;

    /* JADX INFO: renamed from: w */
    private Object f34705w;

    /* JADX INFO: renamed from: x */
    private long f34706x;

    /* JADX INFO: renamed from: y */
    private long f34707y;

    /* JADX INFO: renamed from: z */
    private long f34708z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9222j(EnumC9223k infra) {
        super(infra);
        Intrinsics.checkNotNullParameter(infra, "infra");
        this.f34706x = -1L;
        this.f34707y = -1L;
        this.f34708z = -1L;
        this.f34689A = -1L;
        this.f34690B = -1L;
        this.f34691C = -1L;
        this.f34693E = -1;
        this.f34694F = -1;
        this.f34696H = EnumC9217e.UNKNOWN;
        this.f34697I = EnumC9226n.UNKNOWN;
        this.f34698J = -1L;
        this.f34699K = -1L;
    }

    /* JADX INFO: renamed from: A */
    public final void m39608A(long j10) {
        this.f34708z = j10;
    }

    /* JADX INFO: renamed from: B */
    public final void m39609B(String str) {
        this.f34701s = str;
    }

    /* JADX INFO: renamed from: C */
    public final void m39610C(long j10) {
        this.f34707y = j10;
    }

    /* JADX INFO: renamed from: D */
    public final void m39611D(long j10) {
        this.f34706x = j10;
    }

    /* JADX INFO: renamed from: E */
    public final void m39612E(Throwable th) {
        this.f34695G = th;
    }

    /* JADX INFO: renamed from: F */
    public final void m39613F(InterfaceC9214b.a aVar) {
        this.f34700L = aVar;
    }

    /* JADX INFO: renamed from: G */
    public final void m39614G(Object obj) {
        this.f34705w = obj;
    }

    /* JADX INFO: renamed from: H */
    public final void m39615H(EnumC9217e enumC9217e) {
        Intrinsics.checkNotNullParameter(enumC9217e, "<set-?>");
        this.f34696H = enumC9217e;
    }

    /* JADX INFO: renamed from: I */
    public final void m39616I(Object obj) {
        this.f34703u = obj;
    }

    /* JADX INFO: renamed from: J */
    public final void m39617J(long j10) {
        this.f34691C = j10;
    }

    /* JADX INFO: renamed from: K */
    public final void m39618K(long j10) {
        this.f34690B = j10;
    }

    /* JADX INFO: renamed from: L */
    public final void m39619L(long j10) {
        this.f34699K = j10;
    }

    /* JADX INFO: renamed from: M */
    public final void m39620M(int i10) {
        this.f34694F = i10;
    }

    /* JADX INFO: renamed from: N */
    public final void m39621N(int i10) {
        this.f34693E = i10;
    }

    /* JADX INFO: renamed from: O */
    public final void m39622O(boolean z10) {
        this.f34692D = z10;
    }

    /* JADX INFO: renamed from: P */
    public final void m39623P(String str) {
        this.f34702t = str;
    }

    /* JADX INFO: renamed from: Q */
    public final void m39624Q(long j10) {
        this.f34698J = j10;
    }

    /* JADX INFO: renamed from: R */
    public final void m39625R(boolean z10) {
        this.f34697I = z10 ? EnumC9226n.VISIBLE : EnumC9226n.INVISIBLE;
    }

    /* JADX INFO: renamed from: S */
    public final C9218f m39626S() {
        return new C9218f(m39595j(), this.f34701s, this.f34702t, this.f34703u, this.f34704v, this.f34705w, this.f34706x, this.f34707y, this.f34708z, this.f34689A, this.f34690B, this.f34691C, m39591f(), m39599n(), this.f34692D, this.f34693E, this.f34694F, this.f34695G, this.f34697I, this.f34698J, this.f34699K, null, this.f34700L, m39586a(), m39600o(), m39588c(), m39589d(), m39587b(), m39603r(), m39602q(), m39597l(), m39601p(), CollectionsKt.m34262T0(m39596k()), m39598m(), m39593h(), m39594i(), m39592g(), m39590e());
    }

    /* JADX INFO: renamed from: w */
    public final void m39627w() {
        this.f34702t = null;
        this.f34703u = null;
        this.f34704v = null;
        this.f34705w = null;
        this.f34692D = false;
        this.f34693E = -1;
        this.f34694F = -1;
        this.f34695G = null;
        this.f34696H = EnumC9217e.UNKNOWN;
        this.f34697I = EnumC9226n.UNKNOWN;
        this.f34700L = null;
        m39628x();
        m39604s();
    }

    /* JADX INFO: renamed from: x */
    public final void m39628x() {
        this.f34690B = -1L;
        this.f34691C = -1L;
        this.f34706x = -1L;
        this.f34708z = -1L;
        this.f34689A = -1L;
        this.f34698J = -1L;
        this.f34699K = -1L;
        m39596k().clear();
        m39606u(false);
        m39605t(null);
        m39607v(null);
    }

    /* JADX INFO: renamed from: y */
    public final void m39629y(Object obj) {
        this.f34704v = obj;
    }

    /* JADX INFO: renamed from: z */
    public final void m39630z(long j10) {
        this.f34689A = j10;
    }
}
