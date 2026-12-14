package p034C9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p046D9.C0475i;
import p046D9.C0484r;
import p082G9.InterfaceC0826e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p177O8.C1856U;

/* JADX INFO: renamed from: C9.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0423y extends AbstractC0335A implements InterfaceC0419w, InterfaceC0826e {

    /* JADX INFO: renamed from: d */
    public static final a f1462d = new a(null);

    /* JADX INFO: renamed from: b */
    private final AbstractC0382d0 f1463b;

    /* JADX INFO: renamed from: c */
    private final boolean f1464c;

    /* JADX INFO: renamed from: C9.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final boolean m1607a(AbstractC0360M0 abstractC0360M0) {
            abstractC0360M0.mo1242L0();
            return (abstractC0360M0.mo1242L0().mo267q() instanceof InterfaceC1410m0) || (abstractC0360M0 instanceof C0475i);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ C0423y m1608c(a aVar, AbstractC0360M0 abstractC0360M0, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return aVar.m1610b(abstractC0360M0, z10, z11);
        }

        /* JADX INFO: renamed from: d */
        private final boolean m1609d(AbstractC0360M0 abstractC0360M0, boolean z10) {
            if (!m1607a(abstractC0360M0)) {
                return false;
            }
            InterfaceC1399h interfaceC1399hMo267q = abstractC0360M0.mo1242L0().mo267q();
            C1856U c1856u = interfaceC1399hMo267q instanceof C1856U ? (C1856U) interfaceC1399hMo267q : null;
            if (c1856u == null || c1856u.m7204R0()) {
                return (z10 && (abstractC0360M0.mo1242L0().mo267q() instanceof InterfaceC1410m0)) ? AbstractC0354J0.m1351l(abstractC0360M0) : !C0484r.f1584a.m1906a(abstractC0360M0);
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public final C0423y m1610b(AbstractC0360M0 type, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (type instanceof C0423y) {
                return (C0423y) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!z11 && !m1609d(type, z10)) {
                return null;
            }
            if (type instanceof AbstractC0351I) {
                AbstractC0351I abstractC0351I = (AbstractC0351I) type;
                Intrinsics.m34617b(abstractC0351I.m1332T0().mo1242L0(), abstractC0351I.m1333U0().mo1242L0());
            }
            return new C0423y(AbstractC0357L.m1371c(type).mo1262P0(false), z10, defaultConstructorMarker);
        }

        private a() {
        }
    }

    public /* synthetic */ C0423y(AbstractC0382d0 abstractC0382d0, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0382d0, z10);
    }

    @Override // p034C9.AbstractC0335A, p034C9.AbstractC0367S
    /* JADX INFO: renamed from: M0 */
    public boolean mo1243M0() {
        return false;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1262P0(boolean z10) {
        return z10 ? mo1246U0().mo1262P0(z10) : this;
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: T0 */
    public AbstractC0382d0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C0423y(mo1246U0().mo1263R0(newAttributes), this.f1464c);
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: U0 */
    protected AbstractC0382d0 mo1246U0() {
        return this.f1463b;
    }

    /* JADX INFO: renamed from: X0 */
    public final AbstractC0382d0 m1605X0() {
        return this.f1463b;
    }

    @Override // p034C9.AbstractC0335A
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public C0423y mo1248W0(AbstractC0382d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C0423y(delegate, this.f1464c);
    }

    @Override // p034C9.AbstractC0382d0
    public String toString() {
        return mo1246U0() + " & Any";
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: x */
    public AbstractC0367S mo1338x(AbstractC0367S replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return AbstractC0390h0.m1480e(replacement.mo1379O0(), this.f1464c);
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: y0 */
    public boolean mo1339y0() {
        mo1246U0().mo1242L0();
        return mo1246U0().mo1242L0().mo267q() instanceof InterfaceC1410m0;
    }

    private C0423y(AbstractC0382d0 abstractC0382d0, boolean z10) {
        this.f1463b = abstractC0382d0;
        this.f1464c = z10;
    }
}
