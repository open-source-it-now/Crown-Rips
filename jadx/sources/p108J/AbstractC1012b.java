package p108J;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: J.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1012b {
    /* JADX INFO: renamed from: a */
    static Handler m3870a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
