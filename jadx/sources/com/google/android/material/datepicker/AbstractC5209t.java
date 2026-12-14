package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5209t {

    /* JADX INFO: renamed from: a */
    static AtomicReference f20926a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    static long m23100a(long j10) {
        Calendar calendarM23108i = m23108i();
        calendarM23108i.setTimeInMillis(j10);
        return m23102c(calendarM23108i).getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    private static DateFormat m23101b(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m23107h());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: c */
    static Calendar m23102c(Calendar calendar) {
        Calendar calendarM23109j = m23109j(calendar);
        Calendar calendarM23108i = m23108i();
        calendarM23108i.set(calendarM23109j.get(1), calendarM23109j.get(2), calendarM23109j.get(5));
        return calendarM23108i;
    }

    /* JADX INFO: renamed from: d */
    static DateFormat m23103d(Locale locale) {
        return m23101b("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: e */
    static C5208s m23104e() {
        C5208s c5208s = (C5208s) f20926a.get();
        return c5208s == null ? C5208s.m23097c() : c5208s;
    }

    /* JADX INFO: renamed from: f */
    private static TimeZone m23105f() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: g */
    static Calendar m23106g() {
        Calendar calendarM23098a = m23104e().m23098a();
        calendarM23098a.set(11, 0);
        calendarM23098a.set(12, 0);
        calendarM23098a.set(13, 0);
        calendarM23098a.set(14, 0);
        calendarM23098a.setTimeZone(m23105f());
        return calendarM23098a;
    }

    /* JADX INFO: renamed from: h */
    private static android.icu.util.TimeZone m23107h() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: i */
    static Calendar m23108i() {
        return m23109j(null);
    }

    /* JADX INFO: renamed from: j */
    static Calendar m23109j(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m23105f());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    /* JADX INFO: renamed from: k */
    static DateFormat m23110k(Locale locale) {
        return m23101b("yMMMM", locale);
    }

    /* JADX INFO: renamed from: l */
    static DateFormat m23111l(Locale locale) {
        return m23101b("yMMMMEEEEd", locale);
    }
}
