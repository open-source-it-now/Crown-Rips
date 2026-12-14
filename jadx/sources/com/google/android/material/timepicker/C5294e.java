package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.timepicker.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5294e implements Parcelable {
    public static final Parcelable.Creator<C5294e> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final C5291b f21430a;

    /* JADX INFO: renamed from: b */
    private final C5291b f21431b;

    /* JADX INFO: renamed from: c */
    final int f21432c;

    /* JADX INFO: renamed from: d */
    int f21433d;

    /* JADX INFO: renamed from: e */
    int f21434e;

    /* JADX INFO: renamed from: f */
    int f21435f;

    /* JADX INFO: renamed from: i */
    int f21436i;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5294e createFromParcel(Parcel parcel) {
            return new C5294e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5294e[] newArray(int i10) {
            return new C5294e[i10];
        }
    }

    public C5294e(int i10, int i11, int i12, int i13) {
        this.f21433d = i10;
        this.f21434e = i11;
        this.f21435f = i12;
        this.f21432c = i13;
        this.f21436i = m23749c(i10);
        this.f21430a = new C5291b(59);
        this.f21431b = new C5291b(i13 == 1 ? 23 : 12);
    }

    /* JADX INFO: renamed from: a */
    public static String m23747a(Resources resources, CharSequence charSequence) {
        return m23748b(resources, charSequence, "%02d");
    }

    /* JADX INFO: renamed from: b */
    public static String m23748b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m23749c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5294e)) {
            return false;
        }
        C5294e c5294e = (C5294e) obj;
        return this.f21433d == c5294e.f21433d && this.f21434e == c5294e.f21434e && this.f21432c == c5294e.f21432c && this.f21435f == c5294e.f21435f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21432c), Integer.valueOf(this.f21433d), Integer.valueOf(this.f21434e), Integer.valueOf(this.f21435f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f21433d);
        parcel.writeInt(this.f21434e);
        parcel.writeInt(this.f21435f);
        parcel.writeInt(this.f21432c);
    }

    protected C5294e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
