package p298Y9;

import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: Y9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3057a {

    /* JADX INFO: renamed from: Y9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m11834a(InterfaceC3057a interfaceC3057a, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            return interfaceC3057a.mo11832b(obj);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m11835b(InterfaceC3057a interfaceC3057a, Object obj, int i10, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i10 & 1) != 0) {
                obj = null;
            }
            interfaceC3057a.mo11833c(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo11831a(Object obj, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: b */
    boolean mo11832b(Object obj);

    /* JADX INFO: renamed from: c */
    void mo11833c(Object obj);
}
