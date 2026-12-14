package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.view.Window;
import p156N.AbstractC1641j0;
import p269W4.AbstractC2753a;

/* JADX INFO: renamed from: com.google.android.material.internal.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5217c {
    /* JADX INFO: renamed from: a */
    public static void m23224a(Window window, boolean z10, Integer num, Integer num2) {
        boolean z11 = num == null || num.intValue() == 0;
        boolean z12 = num2 == null || num2.intValue() == 0;
        if (z11 || z12) {
            int iM10684b = AbstractC2753a.m10684b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z11) {
                num = Integer.valueOf(iM10684b);
            }
            if (z12) {
                num2 = Integer.valueOf(iM10684b);
            }
        }
        AbstractC1641j0.m6300b(window, !z10);
        int iM23226c = m23226c(window.getContext(), z10);
        int iM23225b = m23225b(window.getContext(), z10);
        window.setStatusBarColor(iM23226c);
        window.setNavigationBarColor(iM23225b);
        m23229f(window, m23227d(iM23226c, AbstractC2753a.m10690h(num.intValue())));
        m23228e(window, m23227d(iM23225b, AbstractC2753a.m10690h(num2.intValue())));
    }

    /* JADX INFO: renamed from: b */
    private static int m23225b(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return AbstractC2753a.m10684b(context, R.attr.navigationBarColor, -16777216);
    }

    /* JADX INFO: renamed from: c */
    private static int m23226c(Context context, boolean z10) {
        if (z10) {
            return 0;
        }
        return AbstractC2753a.m10684b(context, R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m23227d(int i10, boolean z10) {
        if (AbstractC2753a.m10690h(i10)) {
            return true;
        }
        return i10 == 0 && z10;
    }

    /* JADX INFO: renamed from: e */
    public static void m23228e(Window window, boolean z10) {
        AbstractC1641j0.m6299a(window, window.getDecorView()).m6013d(z10);
    }

    /* JADX INFO: renamed from: f */
    public static void m23229f(Window window, boolean z10) {
        AbstractC1641j0.m6299a(window, window.getDecorView()).m6014e(z10);
    }
}
