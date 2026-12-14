package p190P9;

import p250U9.AbstractC2581O;
import p250U9.C2571E;

/* JADX INFO: renamed from: P9.Z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1978Z0 {

    /* JADX INFO: renamed from: a */
    public static final C1978Z0 f6950a = new C1978Z0();

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f6951b = AbstractC2581O.m10027a(new C2571E("ThreadLocalEventLoop"));

    private C1978Z0() {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC2010l0 m7691a() {
        return (AbstractC2010l0) f6951b.get();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2010l0 m7692b() {
        ThreadLocal threadLocal = f6951b;
        AbstractC2010l0 abstractC2010l0 = (AbstractC2010l0) threadLocal.get();
        if (abstractC2010l0 != null) {
            return abstractC2010l0;
        }
        AbstractC2010l0 abstractC2010l0M7797a = AbstractC2016o0.m7797a();
        threadLocal.set(abstractC2010l0M7797a);
        return abstractC2010l0M7797a;
    }

    /* JADX INFO: renamed from: c */
    public final void m7693c() {
        f6951b.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m7694d(AbstractC2010l0 abstractC2010l0) {
        f6951b.set(abstractC2010l0);
    }
}
