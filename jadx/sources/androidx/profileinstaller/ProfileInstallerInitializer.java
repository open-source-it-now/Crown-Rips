package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p602x0.InterfaceC9319a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC9319a {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3788a {
        /* JADX INFO: renamed from: b */
        public static void m16392b(final Runnable runnable) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.profileinstaller.l
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    runnable.run();
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3789b {
        /* JADX INFO: renamed from: a */
        public static Handler m16393a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3790c {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static void m16387i(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: androidx.profileinstaller.k
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3798h.m16437h(context);
            }
        });
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: a */
    public List mo15607a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C3790c mo15608b(Context context) {
        m16389g(context.getApplicationContext());
        return new C3790c();
    }

    /* JADX INFO: renamed from: g */
    void m16389g(final Context context) {
        C3788a.m16392b(new Runnable() { // from class: androidx.profileinstaller.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f15062a.m16390h(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: h */
    public void m16390h(final Context context) {
        C3789b.m16393a(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: androidx.profileinstaller.j
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m16387i(context);
            }
        }, new Random().nextInt(Math.max(1000, 1)) + 5000);
    }
}
