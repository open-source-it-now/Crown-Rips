package p624y9;

import java.util.List;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;

/* JADX INFO: renamed from: y9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9462w {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC9462w f35426a = new a();

    /* JADX INFO: renamed from: y9.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC9462w {
        a() {
        }

        /* JADX INFO: renamed from: c */
        private static /* synthetic */ void m40235c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p624y9.InterfaceC9462w
        /* JADX INFO: renamed from: a */
        public void mo8093a(InterfaceC1387b interfaceC1387b) {
            if (interfaceC1387b == null) {
                m40235c(2);
            }
        }

        @Override // p624y9.InterfaceC9462w
        /* JADX INFO: renamed from: b */
        public void mo8094b(InterfaceC1393e interfaceC1393e, List list) {
            if (interfaceC1393e == null) {
                m40235c(0);
            }
            if (list == null) {
                m40235c(1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo8093a(InterfaceC1387b interfaceC1387b);

    /* JADX INFO: renamed from: b */
    void mo8094b(InterfaceC1393e interfaceC1393e, List list);
}
