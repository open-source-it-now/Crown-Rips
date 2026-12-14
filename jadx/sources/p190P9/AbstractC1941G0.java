package p190P9;

import kotlin.jvm.internal.Intrinsics;
import p250U9.C2601p;

/* JADX INFO: renamed from: P9.G0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1941G0 extends C2601p implements InterfaceC2001h0, InterfaceC2034x0 {

    /* JADX INFO: renamed from: d */
    public C1943H0 f6897d;

    @Override // p190P9.InterfaceC2001h0
    /* JADX INFO: renamed from: a */
    public void mo7529a() {
        m7531u().m7594v0(this);
    }

    @Override // p190P9.InterfaceC2034x0
    /* JADX INFO: renamed from: b */
    public C1953M0 mo7530b() {
        return null;
    }

    @Override // p190P9.InterfaceC2034x0
    public boolean isActive() {
        return true;
    }

    @Override // p250U9.C2601p
    public String toString() {
        return AbstractC1965T.m7664a(this) + '@' + AbstractC1965T.m7665b(this) + "[job@" + AbstractC1965T.m7665b(m7531u()) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final C1943H0 m7531u() {
        C1943H0 c1943h0 = this.f6897d;
        if (c1943h0 != null) {
            return c1943h0;
        }
        Intrinsics.m34635t("job");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public abstract boolean mo7481v();

    /* JADX INFO: renamed from: w */
    public abstract void mo7482w(Throwable th);

    /* JADX INFO: renamed from: x */
    public final void m7532x(C1943H0 c1943h0) {
        this.f6897d = c1943h0;
    }
}
