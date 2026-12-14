package p141L8;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.InterfaceC0418v0;

/* JADX INFO: renamed from: L8.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1406k0 {

    /* JADX INFO: renamed from: L8.k0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC1406k0 {

        /* JADX INFO: renamed from: a */
        public static final a f4614a = new a();

        private a() {
        }

        @Override // p141L8.InterfaceC1406k0
        /* JADX INFO: renamed from: a */
        public Collection mo5223a(InterfaceC0418v0 currentTypeConstructor, Collection superTypes, Function1 neighbors, Function1 reportLoop) {
            Intrinsics.checkNotNullParameter(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.checkNotNullParameter(superTypes, "superTypes");
            Intrinsics.checkNotNullParameter(neighbors, "neighbors");
            Intrinsics.checkNotNullParameter(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    /* JADX INFO: renamed from: a */
    Collection mo5223a(InterfaceC0418v0 interfaceC0418v0, Collection collection, Function1 function1, Function1 function2);
}
