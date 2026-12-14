package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5195f implements C5190a.c {
    public static final Parcelable.Creator<C5195f> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final long f20816a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5195f createFromParcel(Parcel parcel) {
            return new C5195f(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5195f[] newArray(int i10) {
            return new C5195f[i10];
        }
    }

    /* synthetic */ C5195f(long j10, a aVar) {
        this(j10);
    }

    /* JADX INFO: renamed from: a */
    public static C5195f m23011a(long j10) {
        return new C5195f(j10);
    }

    @Override // com.google.android.material.datepicker.C5190a.c
    /* JADX INFO: renamed from: Y0 */
    public boolean mo22997Y0(long j10) {
        return j10 >= this.f20816a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5195f) && this.f20816a == ((C5195f) obj).f20816a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f20816a)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f20816a);
    }

    private C5195f(long j10) {
        this.f20816a = j10;
    }
}
