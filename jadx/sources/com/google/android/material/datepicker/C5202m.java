package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.google.android.material.datepicker.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5202m implements Comparable, Parcelable {
    public static final Parcelable.Creator<C5202m> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final Calendar f20901a;

    /* JADX INFO: renamed from: b */
    final int f20902b;

    /* JADX INFO: renamed from: c */
    final int f20903c;

    /* JADX INFO: renamed from: d */
    final int f20904d;

    /* JADX INFO: renamed from: e */
    final int f20905e;

    /* JADX INFO: renamed from: f */
    final long f20906f;

    /* JADX INFO: renamed from: i */
    private String f20907i;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5202m createFromParcel(Parcel parcel) {
            return C5202m.m23061b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5202m[] newArray(int i10) {
            return new C5202m[i10];
        }
    }

    private C5202m(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM23102c = AbstractC5209t.m23102c(calendar);
        this.f20901a = calendarM23102c;
        this.f20902b = calendarM23102c.get(2);
        this.f20903c = calendarM23102c.get(1);
        this.f20904d = calendarM23102c.getMaximum(7);
        this.f20905e = calendarM23102c.getActualMaximum(5);
        this.f20906f = calendarM23102c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    static C5202m m23061b(int i10, int i11) {
        Calendar calendarM23108i = AbstractC5209t.m23108i();
        calendarM23108i.set(1, i10);
        calendarM23108i.set(2, i11);
        return new C5202m(calendarM23108i);
    }

    /* JADX INFO: renamed from: c */
    static C5202m m23062c(long j10) {
        Calendar calendarM23108i = AbstractC5209t.m23108i();
        calendarM23108i.setTimeInMillis(j10);
        return new C5202m(calendarM23108i);
    }

    /* JADX INFO: renamed from: d */
    static C5202m m23063d() {
        return new C5202m(AbstractC5209t.m23106g());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5202m c5202m) {
        return this.f20901a.compareTo(c5202m.f20901a);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    int m23065e(int i10) {
        int i11 = this.f20901a.get(7);
        if (i10 <= 0) {
            i10 = this.f20901a.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f20904d : i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5202m)) {
            return false;
        }
        C5202m c5202m = (C5202m) obj;
        return this.f20902b == c5202m.f20902b && this.f20903c == c5202m.f20903c;
    }

    /* JADX INFO: renamed from: f */
    long m23066f(int i10) {
        Calendar calendarM23102c = AbstractC5209t.m23102c(this.f20901a);
        calendarM23102c.set(5, i10);
        return calendarM23102c.getTimeInMillis();
    }

    /* JADX INFO: renamed from: h */
    int m23067h(long j10) {
        Calendar calendarM23102c = AbstractC5209t.m23102c(this.f20901a);
        calendarM23102c.setTimeInMillis(j10);
        return calendarM23102c.get(5);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20902b), Integer.valueOf(this.f20903c)});
    }

    /* JADX INFO: renamed from: j */
    String m23068j() {
        if (this.f20907i == null) {
            this.f20907i = AbstractC5194e.m23007f(this.f20901a.getTimeInMillis());
        }
        return this.f20907i;
    }

    /* JADX INFO: renamed from: k */
    long m23069k() {
        return this.f20901a.getTimeInMillis();
    }

    /* JADX INFO: renamed from: l */
    C5202m m23070l(int i10) {
        Calendar calendarM23102c = AbstractC5209t.m23102c(this.f20901a);
        calendarM23102c.add(2, i10);
        return new C5202m(calendarM23102c);
    }

    /* JADX INFO: renamed from: m */
    int m23071m(C5202m c5202m) {
        if (this.f20901a instanceof GregorianCalendar) {
            return ((c5202m.f20903c - this.f20903c) * 12) + (c5202m.f20902b - this.f20902b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20903c);
        parcel.writeInt(this.f20902b);
    }
}
