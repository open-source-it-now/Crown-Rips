package p238T9;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import p214R9.EnumC2203a;
import p226S9.InterfaceC2322b;

/* JADX INFO: renamed from: T9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2391k extends InterfaceC2322b {

    /* JADX INFO: renamed from: T9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC2322b m9335a(InterfaceC2391k interfaceC2391k, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                coroutineContext = C7991e.f30709a;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                enumC2203a = EnumC2203a.SUSPEND;
            }
            return interfaceC2391k.mo9137d(coroutineContext, i10, enumC2203a);
        }
    }

    /* JADX INFO: renamed from: d */
    InterfaceC2322b mo9137d(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a);
}
