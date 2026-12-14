package p586v9;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import p141L8.InterfaceC1399h;
import p237T8.InterfaceC2378b;
import p449k9.C7922f;

/* JADX INFO: renamed from: v9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9265n {

    /* JADX INFO: renamed from: v9.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Collection m39737a(InterfaceC9265n interfaceC9265n, C9255d c9255d, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i10 & 1) != 0) {
                c9255d = C9255d.f34797o;
            }
            if ((i10 & 2) != 0) {
                function1 = InterfaceC9262k.f34823a.m39735c();
            }
            return interfaceC9265n.mo154f(c9255d, function1);
        }
    }

    /* JADX INFO: renamed from: e */
    InterfaceC1399h mo153e(C7922f c7922f, InterfaceC2378b interfaceC2378b);

    /* JADX INFO: renamed from: f */
    Collection mo154f(C9255d c9255d, Function1 function1);
}
