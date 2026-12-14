package p226S9;

import p238T9.AbstractC2384d;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: S9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2340t extends AbstractC2384d {

    /* JADX INFO: renamed from: a */
    public long f8043a = -1;

    /* JADX INFO: renamed from: b */
    public InterfaceC8486c f8044b;

    @Override // p238T9.AbstractC2384d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo9184a(C2338r c2338r) {
        if (this.f8043a >= 0) {
            return false;
        }
        this.f8043a = c2338r.m9174W();
        return true;
    }

    @Override // p238T9.AbstractC2384d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC8486c[] mo9185b(C2338r c2338r) {
        long j10 = this.f8043a;
        this.f8043a = -1L;
        this.f8044b = null;
        return c2338r.m9173V(j10);
    }
}
