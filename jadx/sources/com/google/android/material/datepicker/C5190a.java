package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5190a implements Parcelable {
    public static final Parcelable.Creator<C5190a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final C5202m f20788a;

    /* JADX INFO: renamed from: b */
    private final C5202m f20789b;

    /* JADX INFO: renamed from: c */
    private final c f20790c;

    /* JADX INFO: renamed from: d */
    private C5202m f20791d;

    /* JADX INFO: renamed from: e */
    private final int f20792e;

    /* JADX INFO: renamed from: f */
    private final int f20793f;

    /* JADX INFO: renamed from: i */
    private final int f20794i;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5190a createFromParcel(Parcel parcel) {
            return new C5190a((C5202m) parcel.readParcelable(C5202m.class.getClassLoader()), (C5202m) parcel.readParcelable(C5202m.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (C5202m) parcel.readParcelable(C5202m.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5190a[] newArray(int i10) {
            return new C5190a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: f */
        static final long f20795f = AbstractC5209t.m23100a(C5202m.m23061b(1900, 0).f20906f);

        /* JADX INFO: renamed from: g */
        static final long f20796g = AbstractC5209t.m23100a(C5202m.m23061b(2100, 11).f20906f);

        /* JADX INFO: renamed from: a */
        private long f20797a;

        /* JADX INFO: renamed from: b */
        private long f20798b;

        /* JADX INFO: renamed from: c */
        private Long f20799c;

        /* JADX INFO: renamed from: d */
        private int f20800d;

        /* JADX INFO: renamed from: e */
        private c f20801e;

        b(C5190a c5190a) {
            this.f20797a = f20795f;
            this.f20798b = f20796g;
            this.f20801e = C5195f.m23011a(Long.MIN_VALUE);
            this.f20797a = c5190a.f20788a.f20906f;
            this.f20798b = c5190a.f20789b.f20906f;
            this.f20799c = Long.valueOf(c5190a.f20791d.f20906f);
            this.f20800d = c5190a.f20792e;
            this.f20801e = c5190a.f20790c;
        }

        /* JADX INFO: renamed from: a */
        public C5190a m22995a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f20801e);
            C5202m c5202mM23062c = C5202m.m23062c(this.f20797a);
            C5202m c5202mM23062c2 = C5202m.m23062c(this.f20798b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f20799c;
            return new C5190a(c5202mM23062c, c5202mM23062c2, cVar, l10 == null ? null : C5202m.m23062c(l10.longValue()), this.f20800d, null);
        }

        /* JADX INFO: renamed from: b */
        public b m22996b(long j10) {
            this.f20799c = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c extends Parcelable {
        /* JADX INFO: renamed from: Y0 */
        boolean mo22997Y0(long j10);
    }

    /* synthetic */ C5190a(C5202m c5202m, C5202m c5202m2, c cVar, C5202m c5202m3, int i10, a aVar) {
        this(c5202m, c5202m2, cVar, c5202m3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5190a)) {
            return false;
        }
        C5190a c5190a = (C5190a) obj;
        return this.f20788a.equals(c5190a.f20788a) && this.f20789b.equals(c5190a.f20789b) && AbstractC1451b.m5365a(this.f20791d, c5190a.f20791d) && this.f20792e == c5190a.f20792e && this.f20790c.equals(c5190a.f20790c);
    }

    /* JADX INFO: renamed from: f */
    public c m22986f() {
        return this.f20790c;
    }

    /* JADX INFO: renamed from: g */
    C5202m m22987g() {
        return this.f20789b;
    }

    /* JADX INFO: renamed from: h */
    int m22988h() {
        return this.f20792e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20788a, this.f20789b, this.f20791d, Integer.valueOf(this.f20792e), this.f20790c});
    }

    /* JADX INFO: renamed from: i */
    int m22989i() {
        return this.f20794i;
    }

    /* JADX INFO: renamed from: j */
    C5202m m22990j() {
        return this.f20791d;
    }

    /* JADX INFO: renamed from: k */
    C5202m m22991k() {
        return this.f20788a;
    }

    /* JADX INFO: renamed from: l */
    int m22992l() {
        return this.f20793f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f20788a, 0);
        parcel.writeParcelable(this.f20789b, 0);
        parcel.writeParcelable(this.f20791d, 0);
        parcel.writeParcelable(this.f20790c, 0);
        parcel.writeInt(this.f20792e);
    }

    private C5190a(C5202m c5202m, C5202m c5202m2, c cVar, C5202m c5202m3, int i10) {
        Objects.requireNonNull(c5202m, "start cannot be null");
        Objects.requireNonNull(c5202m2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f20788a = c5202m;
        this.f20789b = c5202m2;
        this.f20791d = c5202m3;
        this.f20792e = i10;
        this.f20790c = cVar;
        if (c5202m3 != null && c5202m.compareTo(c5202m3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (c5202m3 != null && c5202m3.compareTo(c5202m2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > AbstractC5209t.m23108i().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f20794i = c5202m.m23071m(c5202m2) + 1;
        this.f20793f = (c5202m2.f20903c - c5202m.f20903c) + 1;
    }
}
