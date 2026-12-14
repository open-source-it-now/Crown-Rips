package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: androidx.appcompat.widget.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3391H {

    /* JADX INFO: renamed from: a */
    private static final int[] f12392a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    private static final int[] f12393b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f12394c = new Rect();

    /* JADX INFO: renamed from: androidx.appcompat.widget.H$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Insets m13439a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13434a(Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    static void m13435b(Drawable drawable) {
        String name = drawable.getClass().getName();
        if (Build.VERSION.SDK_INT >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m13436c(drawable);
    }

    /* JADX INFO: renamed from: c */
    private static void m13436c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f12392a);
        } else {
            drawable.setState(f12393b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: d */
    public static Rect m13437d(Drawable drawable) {
        Insets insetsM13439a = a.m13439a(drawable);
        return new Rect(insetsM13439a.left, insetsM13439a.top, insetsM13439a.right, insetsM13439a.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static PorterDuff.Mode m13438e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
