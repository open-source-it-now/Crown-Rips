package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p181P0.InterfaceC1894a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {
    private Context mAppContext;
    private boolean mRunInForeground;
    private volatile boolean mStopped;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* JADX INFO: renamed from: androidx.work.ListenableWorker$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3919a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends AbstractC3919a {

            /* JADX INFO: renamed from: a */
            private final C3926e f16011a;

            public a() {
                this(C3926e.f16076c);
            }

            /* JADX INFO: renamed from: e */
            public C3926e m17780e() {
                return this.f16011a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || a.class != obj.getClass()) {
                    return false;
                }
                return this.f16011a.equals(((a) obj).f16011a);
            }

            public int hashCode() {
                return (a.class.getName().hashCode() * 31) + this.f16011a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f16011a + '}';
            }

            public a(C3926e c3926e) {
                this.f16011a = c3926e;
            }
        }

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC3919a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends AbstractC3919a {

            /* JADX INFO: renamed from: a */
            private final C3926e f16012a;

            public c() {
                this(C3926e.f16076c);
            }

            /* JADX INFO: renamed from: e */
            public C3926e m17781e() {
                return this.f16012a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f16012a.equals(((c) obj).f16012a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f16012a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f16012a + '}';
            }

            public c(C3926e c3926e) {
                this.f16012a = c3926e;
            }
        }

        AbstractC3919a() {
        }

        /* JADX INFO: renamed from: a */
        public static AbstractC3919a m17776a() {
            return new a();
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC3919a m17777b() {
            return new b();
        }

        /* JADX INFO: renamed from: c */
        public static AbstractC3919a m17778c() {
            return new c();
        }

        /* JADX INFO: renamed from: d */
        public static AbstractC3919a m17779d(C3926e c3926e) {
            return new c(c3926e);
        }
    }

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.m17783a();
    }

    public ListenableFuture getForegroundInfoAsync() {
        C3947c c3947cM17973s = C3947c.m17973s();
        c3947cM17973s.mo17964p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c3947cM17973s;
    }

    public final UUID getId() {
        return this.mWorkerParams.m17785c();
    }

    public final C3926e getInputData() {
        return this.mWorkerParams.m17786d();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.m17787e();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.m17789g();
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.m17790h();
    }

    public InterfaceC1894a getTaskExecutor() {
        return this.mWorkerParams.m17791i();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.m17792j();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.m17793k();
    }

    public AbstractC3966z getWorkerFactory() {
        return this.mWorkerParams.m17794l();
    }

    public boolean isRunInForeground() {
        return this.mRunInForeground;
    }

    public final boolean isStopped() {
        return this.mStopped;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final ListenableFuture setForegroundAsync(C3929h c3929h) {
        this.mRunInForeground = true;
        return this.mWorkerParams.m17784b().mo7009a(getApplicationContext(), getId(), c3929h);
    }

    public ListenableFuture setProgressAsync(C3926e c3926e) {
        return this.mWorkerParams.m17788f().mo7010a(getApplicationContext(), getId(), c3926e);
    }

    public void setRunInForeground(boolean z10) {
        this.mRunInForeground = z10;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop() {
        this.mStopped = true;
        onStopped();
    }

    public void onStopped() {
    }
}
