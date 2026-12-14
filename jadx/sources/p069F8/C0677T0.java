package p069F8;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: F8.T0 */
/* JADX INFO: loaded from: classes3.dex */
class C0677T0 implements Function0 {

    /* JADX INFO: renamed from: a */
    private final C0679U0 f2234a;

    /* JADX INFO: renamed from: b */
    private final int f2235b;

    /* JADX INFO: renamed from: c */
    private final Lazy f2236c;

    public C0677T0(C0679U0 c0679u0, int i10, Lazy lazy) {
        this.f2234a = c0679u0;
        this.f2235b = i10;
        this.f2236c = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return C0679U0.m2689v(this.f2234a, this.f2235b, this.f2236c);
    }
}
