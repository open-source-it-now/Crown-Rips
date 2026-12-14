package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import p024C.AbstractC0225d;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3414V {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f12610a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    static final int[] f12611b = {-16842910};

    /* JADX INFO: renamed from: c */
    static final int[] f12612c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    static final int[] f12613d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e */
    static final int[] f12614e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    static final int[] f12615f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g */
    static final int[] f12616g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h */
    static final int[] f12617h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i */
    static final int[] f12618i = new int[0];

    /* JADX INFO: renamed from: j */
    private static final int[] f12619j = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m13649a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC6399j.f24651y0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(AbstractC6399j.f24435D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m13650b(Context context, int i10) {
        ColorStateList colorStateListM13653e = m13653e(context, i10);
        if (colorStateListM13653e != null && colorStateListM13653e.isStateful()) {
            return colorStateListM13653e.getColorForState(f12611b, colorStateListM13653e.getDefaultColor());
        }
        TypedValue typedValueM13654f = m13654f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM13654f, true);
        return m13652d(context, i10, typedValueM13654f.getFloat());
    }

    /* JADX INFO: renamed from: c */
    public static int m13651c(Context context, int i10) {
        int[] iArr = f12619j;
        iArr[0] = i10;
        C3419Z c3419zM13660u = C3419Z.m13660u(context, null, iArr);
        try {
            return c3419zM13660u.m13663b(0, 0);
        } finally {
            c3419zM13660u.m13682x();
        }
    }

    /* JADX INFO: renamed from: d */
    static int m13652d(Context context, int i10, float f10) {
        int iM13651c = m13651c(context, i10);
        return AbstractC0225d.m887k(iM13651c, Math.round(Color.alpha(iM13651c) * f10));
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m13653e(Context context, int i10) {
        int[] iArr = f12619j;
        iArr[0] = i10;
        C3419Z c3419zM13660u = C3419Z.m13660u(context, null, iArr);
        try {
            return c3419zM13660u.m13664c(0);
        } finally {
            c3419zM13660u.m13682x();
        }
    }

    /* JADX INFO: renamed from: f */
    private static TypedValue m13654f() {
        ThreadLocal threadLocal = f12610a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
