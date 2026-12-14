package p156N;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: N.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1615T {

    /* JADX INFO: renamed from: a */
    private static Map f5351a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: N.T$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static float m6051a(VelocityTracker velocityTracker, int i10) {
            return velocityTracker.getAxisVelocity(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6046a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f5351a.containsKey(velocityTracker)) {
                f5351a.put(velocityTracker, new C1616U());
            }
            ((C1616U) f5351a.get(velocityTracker)).m6055a(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6047b(VelocityTracker velocityTracker, int i10) {
        m6048c(velocityTracker, i10, Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m6048c(VelocityTracker velocityTracker, int i10, float f10) {
        velocityTracker.computeCurrentVelocity(i10, f10);
        C1616U c1616uM6050e = m6050e(velocityTracker);
        if (c1616uM6050e != null) {
            c1616uM6050e.m6056c(i10, f10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m6049d(VelocityTracker velocityTracker, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.m6051a(velocityTracker, i10);
        }
        if (i10 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i10 == 1) {
            return velocityTracker.getYVelocity();
        }
        C1616U c1616uM6050e = m6050e(velocityTracker);
        if (c1616uM6050e != null) {
            return c1616uM6050e.m6057d(i10);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private static C1616U m6050e(VelocityTracker velocityTracker) {
        return (C1616U) f5351a.get(velocityTracker);
    }
}
