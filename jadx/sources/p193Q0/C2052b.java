package p193Q0;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: Q0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C2052b {

    /* JADX INFO: renamed from: d */
    private static final C2052b f7086d = new C2052b();

    /* JADX INFO: renamed from: a */
    private final ExecutorService f7087a;

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f7088b;

    /* JADX INFO: renamed from: c */
    private final Executor f7089c;

    /* JADX INFO: renamed from: Q0.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a */
        private ThreadLocal f7090a;

        private b() {
            this.f7090a = new ThreadLocal();
        }

        /* JADX INFO: renamed from: a */
        private int m7895a() {
            Integer num = (Integer) this.f7090a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f7090a.remove();
                return iIntValue;
            }
            this.f7090a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        /* JADX INFO: renamed from: b */
        private int m7896b() {
            Integer num = (Integer) this.f7090a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f7090a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (m7896b() <= 15) {
                    runnable.run();
                } else {
                    C2052b.m7892a().execute(runnable);
                }
                m7895a();
            } catch (Throwable th) {
                m7895a();
                throw th;
            }
        }
    }

    private C2052b() {
        this.f7087a = !m7894c() ? Executors.newCachedThreadPool() : C2051a.m7890b();
        this.f7088b = Executors.newSingleThreadScheduledExecutor();
        this.f7089c = new b();
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorService m7892a() {
        return f7086d.f7087a;
    }

    /* JADX INFO: renamed from: b */
    static Executor m7893b() {
        return f7086d.f7089c;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m7894c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}
