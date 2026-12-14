package p034C9;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p046D9.InterfaceC0471e;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1410m0;
import p462l8.C8206k;
import p486n9.AbstractC8369n;
import p486n9.InterfaceC8378w;

/* JADX INFO: renamed from: C9.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0353J extends AbstractC0351I implements InterfaceC0419w {

    /* JADX INFO: renamed from: e */
    public static final a f1323e = new a(null);

    /* JADX INFO: renamed from: f */
    public static boolean f1324f;

    /* JADX INFO: renamed from: d */
    private boolean f1325d;

    /* JADX INFO: renamed from: C9.J$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0353J(AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
        super(lowerBound, upperBound);
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
    }

    /* JADX INFO: renamed from: X0 */
    private final void m1336X0() {
        if (!f1324f || this.f1325d) {
            return;
        }
        this.f1325d = true;
        AbstractC0357L.m1370b(m1332T0());
        AbstractC0357L.m1370b(m1333U0());
        Intrinsics.m34617b(m1332T0(), m1333U0());
        InterfaceC0471e.f1558a.mo1862b(m1332T0(), m1333U0());
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: P0 */
    public AbstractC0360M0 mo1262P0(boolean z10) {
        return C0370V.m1406e(m1332T0().mo1262P0(z10), m1333U0().mo1262P0(z10));
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: R0 */
    public AbstractC0360M0 mo1263R0(C0410r0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return C0370V.m1406e(m1332T0().mo1263R0(newAttributes), m1333U0().mo1263R0(newAttributes));
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: S0 */
    public AbstractC0382d0 mo1331S0() {
        m1336X0();
        return m1332T0();
    }

    @Override // p034C9.AbstractC0351I
    /* JADX INFO: renamed from: V0 */
    public String mo1334V0(AbstractC8369n renderer, InterfaceC8378w options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        if (!options.mo36126m()) {
            return renderer.mo35971P(renderer.mo35974S(m1332T0()), renderer.mo35974S(m1333U0()), AbstractC0889d.m3417n(this));
        }
        return '(' + renderer.mo35974S(m1332T0()) + ".." + renderer.mo35974S(m1333U0()) + ')';
    }

    @Override // p034C9.AbstractC0360M0
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public AbstractC0351I mo1247V0(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC0367S abstractC0367SMo1549a = kotlinTypeRefiner.mo1549a(m1332T0());
        Intrinsics.m34620e(abstractC0367SMo1549a, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        AbstractC0367S abstractC0367SMo1549a2 = kotlinTypeRefiner.mo1549a(m1333U0());
        Intrinsics.m34620e(abstractC0367SMo1549a2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C0353J((AbstractC0382d0) abstractC0367SMo1549a, (AbstractC0382d0) abstractC0367SMo1549a2);
    }

    @Override // p034C9.AbstractC0351I
    public String toString() {
        return '(' + m1332T0() + ".." + m1333U0() + ')';
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: x */
    public AbstractC0367S mo1338x(AbstractC0367S replacement) {
        AbstractC0360M0 abstractC0360M0M1406e;
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        AbstractC0360M0 abstractC0360M0Mo1379O0 = replacement.mo1379O0();
        if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
            abstractC0360M0M1406e = abstractC0360M0Mo1379O0;
        } else {
            if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0382d0)) {
                throw new C8206k();
            }
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) abstractC0360M0Mo1379O0;
            abstractC0360M0M1406e = C0370V.m1406e(abstractC0382d0, abstractC0382d0.mo1262P0(true));
        }
        return AbstractC0358L0.m1374b(abstractC0360M0M1406e, abstractC0360M0Mo1379O0);
    }

    @Override // p034C9.InterfaceC0419w
    /* JADX INFO: renamed from: y0 */
    public boolean mo1339y0() {
        return (m1332T0().mo1242L0().mo267q() instanceof InterfaceC1410m0) && Intrinsics.m34617b(m1332T0().mo1242L0(), m1333U0().mo1242L0());
    }
}
