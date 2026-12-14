package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.activity.result.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3312a implements Parcelable {
    public static final Parcelable.Creator<C3312a> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    private final int f11674a;

    /* JADX INFO: renamed from: b */
    private final Intent f11675b;

    /* JADX INFO: renamed from: androidx.activity.result.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3312a createFromParcel(Parcel parcel) {
            return new C3312a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3312a[] newArray(int i10) {
            return new C3312a[i10];
        }
    }

    public C3312a(int i10, Intent intent) {
        this.f11674a = i10;
        this.f11675b = intent;
    }

    /* JADX INFO: renamed from: c */
    public static String m12727c(int i10) {
        if (i10 != -1) {
            return i10 != 0 ? String.valueOf(i10) : "RESULT_CANCELED";
        }
        return "RESULT_OK";
    }

    /* JADX INFO: renamed from: a */
    public Intent m12728a() {
        return this.f11675b;
    }

    /* JADX INFO: renamed from: b */
    public int m12729b() {
        return this.f11674a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + m12727c(this.f11674a) + ", data=" + this.f11675b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f11674a);
        parcel.writeInt(this.f11675b == null ? 0 : 1);
        Intent intent = this.f11675b;
        if (intent != null) {
            intent.writeToParcel(parcel, i10);
        }
    }

    C3312a(Parcel parcel) {
        this.f11674a = parcel.readInt();
        this.f11675b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
