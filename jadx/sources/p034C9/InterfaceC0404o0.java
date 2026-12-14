package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1543c;

/* JADX INFO: renamed from: C9.o0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0404o0 {

    /* JADX INFO: renamed from: C9.o0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC0404o0 {

        /* JADX INFO: renamed from: a */
        public static final a f1419a = new a();

        private a() {
        }

        @Override // p034C9.InterfaceC0404o0
        /* JADX INFO: renamed from: a */
        public void mo1512a(InterfaceC1408l0 typeAlias, InterfaceC1410m0 interfaceC1410m0, AbstractC0367S substitutedArgument) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
            Intrinsics.checkNotNullParameter(substitutedArgument, "substitutedArgument");
        }

        @Override // p034C9.InterfaceC0404o0
        /* JADX INFO: renamed from: b */
        public void mo1513b(InterfaceC1408l0 typeAlias) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
        }

        @Override // p034C9.InterfaceC0404o0
        /* JADX INFO: renamed from: c */
        public void mo1514c(InterfaceC1543c annotation) {
            Intrinsics.checkNotNullParameter(annotation, "annotation");
        }

        @Override // p034C9.InterfaceC0404o0
        /* JADX INFO: renamed from: d */
        public void mo1515d(C0348G0 substitutor, AbstractC0367S unsubstitutedArgument, AbstractC0367S argument, InterfaceC1410m0 typeParameter) {
            Intrinsics.checkNotNullParameter(substitutor, "substitutor");
            Intrinsics.checkNotNullParameter(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics.checkNotNullParameter(argument, "argument");
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo1512a(InterfaceC1408l0 interfaceC1408l0, InterfaceC1410m0 interfaceC1410m0, AbstractC0367S abstractC0367S);

    /* JADX INFO: renamed from: b */
    void mo1513b(InterfaceC1408l0 interfaceC1408l0);

    /* JADX INFO: renamed from: c */
    void mo1514c(InterfaceC1543c interfaceC1543c);

    /* JADX INFO: renamed from: d */
    void mo1515d(C0348G0 c0348g0, AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2, InterfaceC1410m0 interfaceC1410m0);
}
