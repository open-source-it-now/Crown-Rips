package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5208s {

    /* JADX INFO: renamed from: c */
    private static final C5208s f20923c = new C5208s(null, null);

    /* JADX INFO: renamed from: a */
    private final Long f20924a;

    /* JADX INFO: renamed from: b */
    private final TimeZone f20925b;

    private C5208s(Long l10, TimeZone timeZone) {
        this.f20924a = l10;
        this.f20925b = timeZone;
    }

    /* JADX INFO: renamed from: c */
    static C5208s m23097c() {
        return f20923c;
    }

    /* JADX INFO: renamed from: a */
    Calendar m23098a() {
        return m23099b(this.f20925b);
    }

    /* JADX INFO: renamed from: b */
    Calendar m23099b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f20924a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
