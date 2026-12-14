package io.sentry.react;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.facebook.react.bridge.Promise;
import io.sentry.InterfaceC7529p2;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.react.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7614w {

    /* JADX INFO: renamed from: a */
    private static final Map f29679a = new a(51, 0.75f, true);

    /* JADX INFO: renamed from: b */
    private static String f29680b = null;

    /* JADX INFO: renamed from: io.sentry.react.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends LinkedHashMap {
        a(int i10, float f10, boolean z10) {
            super(i10, f10, z10);
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > 50;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m33105a(final InterfaceC7529p2 interfaceC7529p2, final Promise promise) {
        try {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: io.sentry.react.v
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    promise.resolve(Double.valueOf(interfaceC7529p2.now().mo31898f() / 1.0E9d));
                }
            });
        } catch (Exception e10) {
            promise.reject("Failed to receive the instance of Choreographer", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m33107c(final Promise promise, final InterfaceC7529p2 interfaceC7529p2) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            promise.reject("GetTimeToDisplay is not able to measure the time to display: Main looper not available.");
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: io.sentry.react.u
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC7614w.m33105a(interfaceC7529p2, promise);
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static Double m33108d(String str) {
        return (Double) f29679a.remove(str);
    }

    /* JADX INFO: renamed from: e */
    public static void m33109e(String str, Double d10) {
        f29679a.put(str, d10);
    }

    /* JADX INFO: renamed from: f */
    public static void m33110f(Double d10) {
        if (f29680b != null) {
            m33109e("ttid-navigation-" + f29680b, d10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m33111g(String str) {
        f29680b = str;
    }
}
