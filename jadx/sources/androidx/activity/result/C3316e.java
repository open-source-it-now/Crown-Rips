package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.result.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3316e implements Parcelable {

    /* JADX INFO: renamed from: a */
    private final IntentSender f11677a;

    /* JADX INFO: renamed from: b */
    private final Intent f11678b;

    /* JADX INFO: renamed from: c */
    private final int f11679c;

    /* JADX INFO: renamed from: d */
    private final int f11680d;

    /* JADX INFO: renamed from: e */
    public static final c f11676e = new c(null);
    public static final Parcelable.Creator<C3316e> CREATOR = new b();

    /* JADX INFO: renamed from: androidx.activity.result.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final IntentSender f11681a;

        /* JADX INFO: renamed from: b */
        private Intent f11682b;

        /* JADX INFO: renamed from: c */
        private int f11683c;

        /* JADX INFO: renamed from: d */
        private int f11684d;

        public a(IntentSender intentSender) {
            Intrinsics.checkNotNullParameter(intentSender, "intentSender");
            this.f11681a = intentSender;
        }

        /* JADX INFO: renamed from: a */
        public final C3316e m12737a() {
            return new C3316e(this.f11681a, this.f11682b, this.f11683c, this.f11684d);
        }

        /* JADX INFO: renamed from: b */
        public final a m12738b(Intent intent) {
            this.f11682b = intent;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m12739c(int i10, int i11) {
            this.f11684d = i10;
            this.f11683c = i11;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3316e createFromParcel(Parcel inParcel) {
            Intrinsics.checkNotNullParameter(inParcel, "inParcel");
            return new C3316e(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3316e[] newArray(int i10) {
            return new C3316e[i10];
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public C3316e(IntentSender intentSender, Intent intent, int i10, int i11) {
        Intrinsics.checkNotNullParameter(intentSender, "intentSender");
        this.f11677a = intentSender;
        this.f11678b = intent;
        this.f11679c = i10;
        this.f11680d = i11;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m12733a() {
        return this.f11678b;
    }

    /* JADX INFO: renamed from: b */
    public final int m12734b() {
        return this.f11679c;
    }

    /* JADX INFO: renamed from: c */
    public final int m12735c() {
        return this.f11680d;
    }

    /* JADX INFO: renamed from: d */
    public final IntentSender m12736d() {
        return this.f11677a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.f11677a, i10);
        dest.writeParcelable(this.f11678b, i10);
        dest.writeInt(this.f11679c);
        dest.writeInt(this.f11680d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C3316e(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        Intrinsics.m34619d(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
