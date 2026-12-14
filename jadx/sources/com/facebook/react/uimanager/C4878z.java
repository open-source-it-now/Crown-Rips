package com.facebook.react.uimanager;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: renamed from: com.facebook.react.uimanager.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4878z {

    /* JADX INFO: renamed from: a */
    public static final C4878z f19384a = new C4878z();

    private C4878z() {
    }

    /* JADX INFO: renamed from: d */
    public static final float m21278d() {
        return C4842e.m21122c().density;
    }

    /* JADX INFO: renamed from: g */
    public static final float m21279g(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        return f10 / C4842e.m21122c().density;
    }

    /* JADX INFO: renamed from: h */
    public static final float m21280h(double d10) {
        return m21281i((float) d10);
    }

    /* JADX INFO: renamed from: i */
    public static final float m21281i(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f10, C4842e.m21122c());
    }

    /* JADX INFO: renamed from: j */
    public static final float m21282j(double d10) {
        return m21285m((float) d10, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: k */
    public static final float m21283k(float f10) {
        return m21285m(f10, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: l */
    public static final float m21284l(float f10, float f11) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        DisplayMetrics displayMetricsM21122c = C4842e.m21122c();
        float fApplyDimension = TypedValue.applyDimension(2, f10, displayMetricsM21122c);
        return f11 >= 1.0f ? Math.min(fApplyDimension, f10 * displayMetricsM21122c.density * f11) : fApplyDimension;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ float m21285m(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return m21284l(f10, f11);
    }

    /* JADX INFO: renamed from: a */
    public final float m21286a(double d10) {
        return m21281i((float) d10);
    }

    /* JADX INFO: renamed from: b */
    public final float m21287b(float f10) {
        return m21281i(f10);
    }

    /* JADX INFO: renamed from: c */
    public final float m21288c(int i10) {
        return m21281i(i10);
    }

    /* JADX INFO: renamed from: e */
    public final float m21289e(float f10) {
        return m21279g(f10);
    }

    /* JADX INFO: renamed from: f */
    public final float m21290f(int i10) {
        return m21279g(i10);
    }
}
