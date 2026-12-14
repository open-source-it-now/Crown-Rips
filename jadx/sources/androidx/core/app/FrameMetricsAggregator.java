package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class FrameMetricsAggregator {

    /* JADX INFO: renamed from: a */
    private final C3536b f13871a;

    /* JADX INFO: renamed from: androidx.core.app.FrameMetricsAggregator$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3535a extends C3536b {

        /* JADX INFO: renamed from: e */
        private static HandlerThread f13872e;

        /* JADX INFO: renamed from: f */
        private static Handler f13873f;

        /* JADX INFO: renamed from: a */
        int f13874a;

        /* JADX INFO: renamed from: b */
        SparseIntArray[] f13875b = new SparseIntArray[9];

        /* JADX INFO: renamed from: c */
        private final ArrayList f13876c = new ArrayList();

        /* JADX INFO: renamed from: d */
        Window.OnFrameMetricsAvailableListener f13877d = new a();

        /* JADX INFO: renamed from: androidx.core.app.FrameMetricsAggregator$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Window.OnFrameMetricsAvailableListener {
            a() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
                C3535a c3535a = C3535a.this;
                if ((c3535a.f13874a & 1) != 0) {
                    c3535a.m14448f(c3535a.f13875b[0], frameMetrics.getMetric(8));
                }
                C3535a c3535a2 = C3535a.this;
                if ((c3535a2.f13874a & 2) != 0) {
                    c3535a2.m14448f(c3535a2.f13875b[1], frameMetrics.getMetric(1));
                }
                C3535a c3535a3 = C3535a.this;
                if ((c3535a3.f13874a & 4) != 0) {
                    c3535a3.m14448f(c3535a3.f13875b[2], frameMetrics.getMetric(3));
                }
                C3535a c3535a4 = C3535a.this;
                if ((c3535a4.f13874a & 8) != 0) {
                    c3535a4.m14448f(c3535a4.f13875b[3], frameMetrics.getMetric(4));
                }
                C3535a c3535a5 = C3535a.this;
                if ((c3535a5.f13874a & 16) != 0) {
                    c3535a5.m14448f(c3535a5.f13875b[4], frameMetrics.getMetric(5));
                }
                C3535a c3535a6 = C3535a.this;
                if ((c3535a6.f13874a & 64) != 0) {
                    c3535a6.m14448f(c3535a6.f13875b[6], frameMetrics.getMetric(7));
                }
                C3535a c3535a7 = C3535a.this;
                if ((c3535a7.f13874a & 32) != 0) {
                    c3535a7.m14448f(c3535a7.f13875b[5], frameMetrics.getMetric(6));
                }
                C3535a c3535a8 = C3535a.this;
                if ((c3535a8.f13874a & 128) != 0) {
                    c3535a8.m14448f(c3535a8.f13875b[7], frameMetrics.getMetric(0));
                }
                C3535a c3535a9 = C3535a.this;
                if ((c3535a9.f13874a & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
                    c3535a9.m14448f(c3535a9.f13875b[8], frameMetrics.getMetric(2));
                }
            }
        }

        C3535a(int i10) {
            this.f13874a = i10;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C3536b
        /* JADX INFO: renamed from: a */
        public void mo14443a(Activity activity) {
            if (f13872e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                f13872e = handlerThread;
                handlerThread.start();
                f13873f = new Handler(f13872e.getLooper());
            }
            for (int i10 = 0; i10 <= 8; i10++) {
                SparseIntArray[] sparseIntArrayArr = this.f13875b;
                if (sparseIntArrayArr[i10] == null && (this.f13874a & (1 << i10)) != 0) {
                    sparseIntArrayArr[i10] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f13877d, f13873f);
            this.f13876c.add(new WeakReference(activity));
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C3536b
        /* JADX INFO: renamed from: b */
        public SparseIntArray[] mo14444b() {
            return this.f13875b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C3536b
        /* JADX INFO: renamed from: c */
        public SparseIntArray[] mo14445c(Activity activity) {
            for (WeakReference weakReference : this.f13876c) {
                if (weakReference.get() == activity) {
                    this.f13876c.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.f13877d);
            return this.f13875b;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C3536b
        /* JADX INFO: renamed from: d */
        public SparseIntArray[] mo14446d() {
            SparseIntArray[] sparseIntArrayArr = this.f13875b;
            this.f13875b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        @Override // androidx.core.app.FrameMetricsAggregator.C3536b
        /* JADX INFO: renamed from: e */
        public SparseIntArray[] mo14447e() {
            for (int size = this.f13876c.size() - 1; size >= 0; size--) {
                WeakReference weakReference = (WeakReference) this.f13876c.get(size);
                Activity activity = (Activity) weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.f13877d);
                    this.f13876c.remove(size);
                }
            }
            return this.f13875b;
        }

        /* JADX INFO: renamed from: f */
        void m14448f(SparseIntArray sparseIntArray, long j10) {
            if (sparseIntArray != null) {
                int i10 = (int) ((500000 + j10) / 1000000);
                if (j10 >= 0) {
                    sparseIntArray.put(i10, sparseIntArray.get(i10) + 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.FrameMetricsAggregator$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3536b {
        C3536b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo14443a(Activity activity);

        /* JADX INFO: renamed from: b */
        public abstract SparseIntArray[] mo14444b();

        /* JADX INFO: renamed from: c */
        public abstract SparseIntArray[] mo14445c(Activity activity);

        /* JADX INFO: renamed from: d */
        public abstract SparseIntArray[] mo14446d();

        /* JADX INFO: renamed from: e */
        public abstract SparseIntArray[] mo14447e();
    }

    public FrameMetricsAggregator() {
        this(1);
    }

    /* JADX INFO: renamed from: a */
    public void m14438a(Activity activity) {
        this.f13871a.mo14443a(activity);
    }

    /* JADX INFO: renamed from: b */
    public SparseIntArray[] m14439b() {
        return this.f13871a.mo14444b();
    }

    /* JADX INFO: renamed from: c */
    public SparseIntArray[] m14440c(Activity activity) {
        return this.f13871a.mo14445c(activity);
    }

    /* JADX INFO: renamed from: d */
    public SparseIntArray[] m14441d() {
        return this.f13871a.mo14446d();
    }

    /* JADX INFO: renamed from: e */
    public SparseIntArray[] m14442e() {
        return this.f13871a.mo14447e();
    }

    public FrameMetricsAggregator(int i10) {
        this.f13871a = new C3535a(i10);
    }
}
