package p214R9;

import com.google.android.gms.internal.measurement.AbstractC5128a;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1999g1;
import p250U9.AbstractC2568B;
import p250U9.AbstractC2609x;

/* JADX INFO: renamed from: R9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2214l extends AbstractC2568B {

    /* JADX INFO: renamed from: e */
    private final C2207e f7450e;

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ AtomicReferenceArray f7451f;

    public C2214l(long j10, C2214l c2214l, C2207e c2207e, int i10) {
        super(j10, c2214l, i10);
        this.f7450e = c2207e;
        this.f7451f = new AtomicReferenceArray(AbstractC2208f.f7424b * 2);
    }

    /* JADX INFO: renamed from: E */
    private final void m8514E(int i10, Object obj) {
        m8515z().set(i10 * 2, obj);
    }

    /* JADX INFO: renamed from: z */
    private final /* synthetic */ AtomicReferenceArray m8515z() {
        return this.f7451f;
    }

    /* JADX INFO: renamed from: A */
    public final Object m8516A(int i10) {
        return m8515z().get(i10 * 2);
    }

    /* JADX INFO: renamed from: B */
    public final Object m8517B(int i10) {
        return m8515z().get((i10 * 2) + 1);
    }

    /* JADX INFO: renamed from: C */
    public final void m8518C(int i10, boolean z10) {
        if (z10) {
            m8527y().m8450a1((this.f9142c * ((long) AbstractC2208f.f7424b)) + ((long) i10));
        }
        m9996t();
    }

    /* JADX INFO: renamed from: D */
    public final Object m8519D(int i10) {
        Object objM8516A = m8516A(i10);
        m8525w(i10);
        return objM8516A;
    }

    /* JADX INFO: renamed from: F */
    public final void m8520F(int i10, Object obj) {
        m8515z().set((i10 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: G */
    public final void m8521G(int i10, Object obj) {
        m8514E(i10, obj);
    }

    @Override // p250U9.AbstractC2568B
    /* JADX INFO: renamed from: r */
    public int mo8522r() {
        return AbstractC2208f.f7424b;
    }

    @Override // p250U9.AbstractC2568B
    /* JADX INFO: renamed from: s */
    public void mo8523s(int i10, Throwable th, CoroutineContext coroutineContext) {
        Function1 function1;
        Function1 function2;
        int i11 = AbstractC2208f.f7424b;
        boolean z10 = i10 >= i11;
        if (z10) {
            i10 -= i11;
        }
        Object objM8516A = m8516A(i10);
        while (true) {
            Object objM8517B = m8517B(i10);
            if ((objM8517B instanceof InterfaceC1999g1) || (objM8517B instanceof C2225w)) {
                if (m8524v(i10, objM8517B, z10 ? AbstractC2208f.f7432j : AbstractC2208f.f7433k)) {
                    m8525w(i10);
                    m8518C(i10, !z10);
                    if (!z10 || (function1 = m8527y().f7418b) == null) {
                        return;
                    }
                    AbstractC2609x.m10136a(function1, objM8516A, coroutineContext);
                    return;
                }
            } else {
                if (objM8517B == AbstractC2208f.f7432j || objM8517B == AbstractC2208f.f7433k) {
                    break;
                }
                if (objM8517B != AbstractC2208f.f7429g && objM8517B != AbstractC2208f.f7428f) {
                    if (objM8517B == AbstractC2208f.f7431i || objM8517B == AbstractC2208f.f7426d || objM8517B == AbstractC2208f.m8499z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM8517B).toString());
                }
            }
        }
        m8525w(i10);
        if (!z10 || (function2 = m8527y().f7418b) == null) {
            return;
        }
        AbstractC2609x.m10136a(function2, objM8516A, coroutineContext);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8524v(int i10, Object obj, Object obj2) {
        return AbstractC5128a.m22358a(m8515z(), (i10 * 2) + 1, obj, obj2);
    }

    /* JADX INFO: renamed from: w */
    public final void m8525w(int i10) {
        m8514E(i10, null);
    }

    /* JADX INFO: renamed from: x */
    public final Object m8526x(int i10, Object obj) {
        return m8515z().getAndSet((i10 * 2) + 1, obj);
    }

    /* JADX INFO: renamed from: y */
    public final C2207e m8527y() {
        C2207e c2207e = this.f7450e;
        Intrinsics.m34619d(c2207e);
        return c2207e;
    }
}
