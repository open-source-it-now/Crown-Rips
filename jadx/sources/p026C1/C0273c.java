package p026C1;

/* JADX INFO: renamed from: C1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0273c implements InterfaceC0280j {

    /* JADX INFO: renamed from: C1.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0279i {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InterfaceC0276f.a aVar, InterfaceC0276f.a aVar2) {
            long jMo1020d = aVar.mo1020d();
            long jMo1020d2 = aVar2.mo1020d();
            if (jMo1020d < jMo1020d2) {
                return -1;
            }
            return jMo1020d2 == jMo1020d ? 0 : 1;
        }
    }

    @Override // p026C1.InterfaceC0280j
    public InterfaceC0279i get() {
        return new a();
    }
}
