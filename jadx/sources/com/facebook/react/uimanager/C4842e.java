package com.facebook.react.uimanager;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;
import p024C.C0226e;
import p156N.AbstractC1618W;
import p156N.C1669x0;

/* JADX INFO: renamed from: com.facebook.react.uimanager.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4842e {

    /* JADX INFO: renamed from: a */
    public static final C4842e f19300a = new C4842e();

    /* JADX INFO: renamed from: b */
    private static DisplayMetrics f19301b;

    /* JADX INFO: renamed from: c */
    private static DisplayMetrics f19302c;

    private C4842e() {
    }

    /* JADX INFO: renamed from: b */
    public static final long m21121b(Activity activity) {
        Window window;
        View decorView;
        C1669x0 c1669x0M6064D;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (c1669x0M6064D = AbstractC1618W.m6064D(decorView)) == null) {
            return 0L;
        }
        C0226e c0226eM6400f = c1669x0M6064D.m6400f(C1669x0.o.m6461g() | C1669x0.o.m6460f() | C1669x0.o.m6456b());
        Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
        int i10 = c0226eM6400f.f887b + c0226eM6400f.f889d;
        C4842e c4842e = f19300a;
        C4878z c4878z = C4878z.f19384a;
        DisplayMetrics displayMetrics = f19302c;
        if (displayMetrics == null) {
            throw new IllegalStateException("Required value was null.");
        }
        float fM21289e = c4878z.m21289e(displayMetrics.widthPixels);
        DisplayMetrics displayMetrics2 = f19302c;
        if (displayMetrics2 != null) {
            return c4842e.m21126a(fM21289e, c4878z.m21289e(displayMetrics2.heightPixels - i10));
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: c */
    public static final DisplayMetrics m21122c() {
        DisplayMetrics displayMetrics = f19302c;
        if (displayMetrics == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        Intrinsics.m34620e(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    /* JADX INFO: renamed from: e */
    public static final DisplayMetrics m21123e() {
        DisplayMetrics displayMetrics = f19301b;
        if (displayMetrics == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        Intrinsics.m34620e(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    /* JADX INFO: renamed from: f */
    public static final void m21124f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        f19301b = displayMetrics;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        } catch (Exception unused) {
        }
        displayMetrics2.scaledDensity = displayMetrics.scaledDensity;
        f19302c = displayMetrics2;
    }

    /* JADX INFO: renamed from: g */
    public static final void m21125g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f19302c != null) {
            return;
        }
        m21124f(context);
    }

    /* JADX INFO: renamed from: a */
    public final long m21126a(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f10)) << 32) | ((long) Float.floatToRawIntBits(f11));
    }

    /* JADX INFO: renamed from: d */
    public final int m21127d(Activity activity) {
        Window window;
        View decorView;
        C1669x0 c1669x0M6064D;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (c1669x0M6064D = AbstractC1618W.m6064D(decorView)) == null) {
            return 0;
        }
        return c1669x0M6064D.m6400f(C1669x0.o.m6461g() | C1669x0.o.m6460f() | C1669x0.o.m6456b()).f887b;
    }
}
