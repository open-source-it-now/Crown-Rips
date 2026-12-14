package p243U2;

import android.util.SparseIntArray;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: U2.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2480j {

    /* JADX INFO: renamed from: a */
    public static final C2480j f8718a = new C2480j();

    private C2480j() {
    }

    /* JADX INFO: renamed from: a */
    public static final C2496z m9563a() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(Http2.INITIAL_MAX_FRAME_SIZE, 5);
        return new C2496z(81920, 1048576, sparseIntArray);
    }
}
