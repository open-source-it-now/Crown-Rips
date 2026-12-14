package p156N;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import com.google.android.gms.common.api.Api;
import java.util.Objects;
import p144M.InterfaceC1457h;

/* JADX INFO: renamed from: N.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1621Z {

    /* JADX INFO: renamed from: N.Z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static float m6211a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* JADX INFO: renamed from: b */
        static float m6212b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: renamed from: N.Z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static boolean m6213a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: renamed from: N.Z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static int m6214a(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i10, i11, i12);
        }

        /* JADX INFO: renamed from: b */
        static int m6215b(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m6201a(Resources resources, int i10, InterfaceC1457h interfaceC1457h, int i11) {
        int dimensionPixelSize;
        if (i10 != -1) {
            return (i10 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i10)) < 0) ? i11 : dimensionPixelSize;
        }
        return ((Integer) interfaceC1457h.get()).intValue();
    }

    /* JADX INFO: renamed from: b */
    private static int m6202b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    /* JADX INFO: renamed from: c */
    private static int m6203c(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m6202b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private static int m6204d(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m6202b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static float m6205e(ViewConfiguration viewConfiguration, Context context) {
        return a.m6211a(viewConfiguration);
    }

    /* JADX INFO: renamed from: f */
    public static int m6206f(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m6214a(viewConfiguration, i10, i11, i12);
        }
        if (!m6209i(i10, i11, i12)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM6203c = m6203c(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m6201a(resources, iM6203c, new InterfaceC1457h() { // from class: N.X
            @Override // p144M.InterfaceC1457h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: g */
    public static int m6207g(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m6215b(viewConfiguration, i10, i11, i12);
        }
        if (!m6209i(i10, i11, i12)) {
            return Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        Resources resources = context.getResources();
        int iM6204d = m6204d(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m6201a(resources, iM6204d, new InterfaceC1457h() { // from class: N.Y
            @Override // p144M.InterfaceC1457h
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX INFO: renamed from: h */
    public static float m6208h(ViewConfiguration viewConfiguration, Context context) {
        return a.m6212b(viewConfiguration);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m6209i(int i10, int i11, int i12) {
        InputDevice device = InputDevice.getDevice(i10);
        return (device == null || device.getMotionRange(i11, i12) == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6210j(ViewConfiguration viewConfiguration, Context context) {
        return b.m6213a(viewConfiguration);
    }
}
