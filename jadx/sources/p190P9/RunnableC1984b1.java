package p190P9;

import p250U9.C2567A;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: P9.b1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class RunnableC1984b1 extends C2567A implements Runnable {

    /* JADX INFO: renamed from: e */
    public final long f6956e;

    public RunnableC1984b1(long j10, InterfaceC8486c interfaceC8486c) {
        super(interfaceC8486c.getContext(), interfaceC8486c);
        this.f6956e = j10;
    }

    @Override // p190P9.AbstractC1979a, p190P9.C1943H0
    /* JADX INFO: renamed from: j0 */
    public String mo7590j0() {
        return super.mo7590j0() + "(timeMillis=" + this.f6956e + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        m7572C(AbstractC1987c1.m7710a(this.f6956e, AbstractC1977Z.m7690b(getContext()), this));
    }
}
