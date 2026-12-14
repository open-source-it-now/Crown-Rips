package p404h3;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.facebook.C4322M;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p393g3.C6654c;
import p393g3.C6662k;
import p430j3.C7754a;

/* JADX INFO: renamed from: h3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6706b {

    /* JADX INFO: renamed from: a */
    public static final C6706b f26538a = new C6706b();

    /* JADX INFO: renamed from: b */
    private static final int f26539b = Process.myUid();

    /* JADX INFO: renamed from: c */
    private static final ScheduledExecutorService f26540c = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d */
    private static String f26541d = "";

    /* JADX INFO: renamed from: e */
    private static final Runnable f26542e = new Runnable() { // from class: h3.a
        @Override // java.lang.Runnable
        public final void run() {
            C6706b.m29456b();
        }
    };

    private C6706b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m29456b() {
        if (C7754a.m33777c(C6706b.class)) {
            return;
        }
        try {
            Object systemService = C4322M.m19014m().getSystemService("activity");
            Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            m29457c((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, C6706b.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29457c(ActivityManager activityManager) {
        if (C7754a.m33777c(C6706b.class) || activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f26539b) {
                        Thread thread = Looper.getMainLooper().getThread();
                        Intrinsics.checkNotNullExpressionValue(thread, "getMainLooper().thread");
                        String strM29177g = C6662k.m29177g(thread);
                        if (!Intrinsics.m34617b(strM29177g, f26541d) && C6662k.m29181k(thread)) {
                            f26541d = strM29177g;
                            C6654c.a.m29156a(processErrorStateInfo.shortMsg, strM29177g).m29155g();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C6706b.class);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m29458d() {
        if (C7754a.m33777c(C6706b.class)) {
            return;
        }
        try {
            f26540c.scheduleWithFixedDelay(f26542e, 0L, 500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C7754a.m33776b(th, C6706b.class);
        }
    }
}
