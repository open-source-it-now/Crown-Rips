package p214R9;

import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: R9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2224v {

    /* JADX INFO: renamed from: R9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m8536a(InterfaceC2224v interfaceC2224v, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return interfaceC2224v.mo8452c(th);
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo8449a(Object obj, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: c */
    boolean mo8452c(Throwable th);

    /* JADX INFO: renamed from: m */
    Object mo8457m(Object obj);
}
