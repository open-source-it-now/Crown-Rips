package p096I;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: I.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0902g {

    /* JADX INFO: renamed from: I.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        public static Handler m3447a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Handler m3446a(Looper looper) {
        return a.m3447a(looper);
    }
}
