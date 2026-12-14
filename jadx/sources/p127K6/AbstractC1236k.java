package p127K6;

import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: K6.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1236k {

    /* JADX INFO: renamed from: a */
    private static final String[] f4071a = {"POST", "PUT", "PATCH"};

    /* JADX INFO: renamed from: a */
    public static final RequestBody m4652a(String method, byte[] bArr, MediaType mediaType) {
        MediaType mediaType2;
        Intrinsics.checkNotNullParameter(method, "method");
        if (bArr != null) {
            RequestBody requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, mediaType, 0, 0, 6, (Object) null);
            mediaType2 = mediaType;
            if (requestBodyCreate$default != null) {
                return requestBodyCreate$default;
            }
        } else {
            mediaType2 = mediaType;
        }
        if (AbstractC7967j.m34436C(f4071a, method)) {
            return RequestBody.Companion.create$default(RequestBody.INSTANCE, new byte[0], mediaType2, 0, 0, 6, (Object) null);
        }
        return null;
    }
}
