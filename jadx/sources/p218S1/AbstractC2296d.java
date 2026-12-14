package p218S1;

import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: S1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2296d {

    /* JADX INFO: renamed from: S1.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0927n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f7872a;

        a(Throwable th) {
            this.f7872a = th;
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC2295c get() {
            return AbstractC2296d.m8980b(this.f7872a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0927n m8979a(Throwable th) {
        return new a(th);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2295c m8980b(Throwable th) {
        C2301i c2301iM9012w = C2301i.m9012w();
        c2301iM9012w.mo8969o(th);
        return c2301iM9012w;
    }
}
