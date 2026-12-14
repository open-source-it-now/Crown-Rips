package p012B;

import android.content.res.TypedArray;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: B.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0094e {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m401a(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            AbstractC0095f.m402a((ExecutorService) obj);
        } else if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
        } else {
            AbstractC0096g.m403a(obj);
        }
    }
}
