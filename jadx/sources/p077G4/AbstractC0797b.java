package p077G4;

/* JADX INFO: renamed from: G4.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0797b {
    /* JADX INFO: renamed from: a */
    public static Object m3144a(int i10, Object obj, InterfaceC0796a interfaceC0796a, InterfaceC0798c interfaceC0798c) {
        Object objApply;
        if (i10 < 1) {
            return interfaceC0796a.apply(obj);
        }
        do {
            objApply = interfaceC0796a.apply(obj);
            obj = interfaceC0798c.mo3145a(obj, objApply);
            if (obj == null) {
                break;
            }
            i10--;
        } while (i10 >= 1);
        return objApply;
    }
}
