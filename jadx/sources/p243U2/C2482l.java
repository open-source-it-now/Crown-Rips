package p243U2;

import android.util.SparseIntArray;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: U2.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2482l {

    /* JADX INFO: renamed from: a */
    public static final C2482l f8721a = new C2482l();

    private C2482l() {
    }

    /* JADX INFO: renamed from: a */
    public static final C2496z m9566a() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(UserVerificationMethods.USER_VERIFY_ALL, 5);
        sparseIntArray.put(2048, 5);
        sparseIntArray.put(4096, 5);
        sparseIntArray.put(8192, 5);
        sparseIntArray.put(Http2.INITIAL_MAX_FRAME_SIZE, 5);
        sparseIntArray.put(32768, 5);
        sparseIntArray.put(65536, 5);
        sparseIntArray.put(131072, 5);
        sparseIntArray.put(262144, 2);
        sparseIntArray.put(524288, 2);
        sparseIntArray.put(1048576, 2);
        C2482l c2482l = f8721a;
        return new C2496z(c2482l.m9568c(), c2482l.m9567b(), sparseIntArray);
    }

    /* JADX INFO: renamed from: b */
    private final int m9567b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return iMin < 16777216 ? iMin / 2 : (iMin / 4) * 3;
    }

    /* JADX INFO: renamed from: c */
    private final int m9568c() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 3145728;
        }
        return iMin < 33554432 ? 6291456 : 12582912;
    }
}
