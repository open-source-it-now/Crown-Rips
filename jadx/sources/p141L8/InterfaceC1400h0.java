package p141L8;

/* JADX INFO: renamed from: L8.h0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1400h0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1400h0 f4611a = new a();

    /* JADX INFO: renamed from: L8.h0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC1400h0 {
        a() {
        }

        /* JADX INFO: renamed from: d */
        private static /* synthetic */ void m5220d(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
        }

        @Override // p141L8.InterfaceC1400h0
        /* JADX INFO: renamed from: a */
        public InterfaceC1402i0 mo5219a() {
            InterfaceC1402i0 interfaceC1402i0 = InterfaceC1402i0.f4612a;
            if (interfaceC1402i0 == null) {
                m5220d(0);
            }
            return interfaceC1402i0;
        }

        public String toString() {
            return "NO_SOURCE";
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1402i0 mo5219a();
}
