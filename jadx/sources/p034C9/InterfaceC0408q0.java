package p034C9;

import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;

/* JADX INFO: renamed from: C9.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0408q0 {

    /* JADX INFO: renamed from: C9.q0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ C0410r0 m1548a(InterfaceC0408q0 interfaceC0408q0, InterfaceC1548h interfaceC1548h, InterfaceC0418v0 interfaceC0418v0, InterfaceC1409m interfaceC1409m, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                interfaceC0418v0 = null;
            }
            if ((i10 & 4) != 0) {
                interfaceC1409m = null;
            }
            return interfaceC0408q0.mo1547a(interfaceC1548h, interfaceC0418v0, interfaceC1409m);
        }
    }

    /* JADX INFO: renamed from: a */
    C0410r0 mo1547a(InterfaceC1548h interfaceC1548h, InterfaceC0418v0 interfaceC0418v0, InterfaceC1409m interfaceC1409m);
}
