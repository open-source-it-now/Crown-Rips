package com.google.android.material.datepicker;

import android.content.Context;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p173O4.AbstractC1792h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5194e {
    /* JADX INFO: renamed from: a */
    static String m23002a(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strM23005d = m23005d(j10);
        if (z10) {
            strM23005d = String.format(context.getString(AbstractC1792h.f6080q), strM23005d);
        }
        if (z11) {
            return String.format(context.getString(AbstractC1792h.f6079p), strM23005d);
        }
        return z12 ? String.format(context.getString(AbstractC1792h.f6076m), strM23005d) : strM23005d;
    }

    /* JADX INFO: renamed from: b */
    static String m23003b(long j10) {
        return m23004c(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: c */
    static String m23004c(long j10, Locale locale) {
        return AbstractC5209t.m23103d(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: d */
    static String m23005d(long j10) {
        return m23010i(j10) ? m23003b(j10) : m23008g(j10);
    }

    /* JADX INFO: renamed from: e */
    static String m23006e(Context context, int i10) {
        return AbstractC5209t.m23106g().get(1) == i10 ? String.format(context.getString(AbstractC1792h.f6077n), Integer.valueOf(i10)) : String.format(context.getString(AbstractC1792h.f6078o), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: f */
    static String m23007f(long j10) {
        return AbstractC5209t.m23110k(Locale.getDefault()).format(new Date(j10));
    }

    /* JADX INFO: renamed from: g */
    static String m23008g(long j10) {
        return m23009h(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: h */
    static String m23009h(long j10, Locale locale) {
        return AbstractC5209t.m23111l(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: i */
    private static boolean m23010i(long j10) {
        Calendar calendarM23106g = AbstractC5209t.m23106g();
        Calendar calendarM23108i = AbstractC5209t.m23108i();
        calendarM23108i.setTimeInMillis(j10);
        return calendarM23106g.get(1) == calendarM23108i.get(1);
    }
}
