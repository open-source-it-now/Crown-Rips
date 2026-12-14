package p579v2;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import p098I1.InterfaceC0918e;

/* JADX INFO: renamed from: v2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9224l {

    /* JADX INFO: renamed from: a */
    public static final C9224l f34715a = new C9224l();

    private C9224l() {
    }

    /* JADX INFO: renamed from: a */
    public static final Uri m39632a(Object obj, Object obj2, Object[] objArr, InterfaceC0918e requestToUri) {
        Intrinsics.checkNotNullParameter(requestToUri, "requestToUri");
        Uri uri = obj != null ? (Uri) requestToUri.apply(obj) : null;
        if (uri != null) {
            return uri;
        }
        if (objArr != null && objArr.length != 0) {
            Object obj3 = objArr[0];
            Uri uri2 = obj3 != null ? (Uri) requestToUri.apply(obj3) : null;
            if (uri2 != null) {
                return uri2;
            }
        }
        if (obj2 != null) {
            return (Uri) requestToUri.apply(obj2);
        }
        return null;
    }
}
