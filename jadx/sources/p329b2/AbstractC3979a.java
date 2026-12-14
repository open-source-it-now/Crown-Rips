package p329b2;

import android.os.Looper;

/* JADX INFO: renamed from: b2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3979a {

    /* JADX INFO: renamed from: a */
    private static AbstractC3979a f16468a;

    /* JADX INFO: renamed from: b2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        void release();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized AbstractC3979a m18177b() {
        try {
            if (f16468a == null) {
                f16468a = new C3980b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16468a;
    }

    /* JADX INFO: renamed from: c */
    static boolean m18178c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18179a(a aVar);

    /* JADX INFO: renamed from: d */
    public abstract void mo18180d(a aVar);
}
