package p292Y3;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y3.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2955f0 {

    /* JADX INFO: renamed from: a */
    private final C2945a0 f10539a;

    /* JADX INFO: renamed from: b */
    private LifecycleState f10540b;

    /* JADX INFO: renamed from: Y3.f0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10541a;

        static {
            int[] iArr = new int[LifecycleState.values().length];
            try {
                iArr[LifecycleState.BEFORE_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LifecycleState.RESUMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LifecycleState.BEFORE_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10541a = iArr;
        }
    }

    public C2955f0(C2945a0 stateTracker) {
        Intrinsics.checkNotNullParameter(stateTracker, "stateTracker");
        this.f10539a = stateTracker;
        this.f10540b = LifecycleState.BEFORE_CREATE;
    }

    /* JADX INFO: renamed from: a */
    public final LifecycleState m11464a() {
        return this.f10540b;
    }

    /* JADX INFO: renamed from: b */
    public final void m11465b(ReactContext reactContext) {
        if (reactContext != null) {
            int i10 = a.f10541a[this.f10540b.ordinal()];
            if (i10 == 2) {
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostPause()", null, 2, null);
                reactContext.onHostPause();
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostDestroy()", null, 2, null);
                reactContext.onHostDestroy();
            } else if (i10 == 3) {
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostDestroy()", null, 2, null);
                reactContext.onHostDestroy();
            }
        }
        this.f10540b = LifecycleState.BEFORE_CREATE;
    }

    /* JADX INFO: renamed from: c */
    public final void m11466c(ReactContext reactContext, Activity activity) {
        if (reactContext != null) {
            int i10 = a.f10541a[this.f10540b.ordinal()];
            if (i10 == 1) {
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostResume()", null, 2, null);
                reactContext.onHostResume(activity);
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostPause()", null, 2, null);
                reactContext.onHostPause();
            } else if (i10 == 2) {
                C2945a0.m11449b(this.f10539a, "ReactContext.onHostPause()", null, 2, null);
                reactContext.onHostPause();
            }
        }
        this.f10540b = LifecycleState.BEFORE_RESUME;
    }

    /* JADX INFO: renamed from: d */
    public final void m11467d(ReactContext reactContext, Activity activity) {
        LifecycleState lifecycleState = this.f10540b;
        LifecycleState lifecycleState2 = LifecycleState.RESUMED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        if (reactContext != null) {
            C2945a0.m11449b(this.f10539a, "ReactContext.onHostResume()", null, 2, null);
            reactContext.onHostResume(activity);
        }
        this.f10540b = lifecycleState2;
    }

    /* JADX INFO: renamed from: e */
    public final void m11468e(ReactContext currentContext, Activity activity) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        if (this.f10540b == LifecycleState.RESUMED) {
            C2945a0.m11449b(this.f10539a, "ReactContext.onHostResume()", null, 2, null);
            currentContext.onHostResume(activity);
        }
    }
}
