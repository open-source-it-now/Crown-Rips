package p407h6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: h6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6737b {

    /* JADX INFO: renamed from: a */
    private static C6737b f26704a;

    /* JADX INFO: renamed from: b */
    static ExecutorService f26705b;

    /* JADX INFO: renamed from: c */
    static final Handler f26706c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m29561a() {
        f26704a = new C6737b();
        f26705b = Executors.newSingleThreadExecutor();
    }
}
